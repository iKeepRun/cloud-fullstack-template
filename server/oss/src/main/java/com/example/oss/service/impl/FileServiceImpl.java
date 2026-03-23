package com.example.oss.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.BusinessException;
import com.example.common.Constants;
import com.example.common.ResultCode;
import com.example.common.request.PageRequest;
import com.example.common.response.PageResponse;
import com.example.oss.MinioProperties;
import com.example.oss.MinioTemplate;
import com.example.oss.entity.FileEntity;
import com.example.oss.mapper.FileMapper;
import com.example.oss.service.FileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final MinioTemplate minioTemplate;
    private final MinioProperties minioProperties;
    private final FileMapper fileMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public FileEntity uploadFile(byte[] data, String originalName, String fileName, String contentType) {
        String bucketName = minioProperties.getBucketName();
        minioTemplate.createBucket(bucketName);

        String objectName = UUID.randomUUID().toString().replace("-", "") + getFileExtension(fileName);

        try (ByteArrayInputStream stream = new ByteArrayInputStream(data)) {
            minioTemplate.uploadFile(bucketName, objectName, stream, data.length, contentType);
        } catch (IOException e) {
            throw new BusinessException("文件上传失败");
        }

        FileEntity fileEntity = new FileEntity();
        fileEntity.setFileName(objectName);
        fileEntity.setOriginalName(originalName);
        fileEntity.setFilePath(objectName);
        fileEntity.setFileSize((long) data.length);
        fileEntity.setFileType(contentType);
        fileEntity.setBucketName(bucketName);
        fileEntity.setAccessUrl(buildAccessUrl(objectName));
        fileEntity.setStatus(Constants.Status.NORMAL);
        fileEntity.setCreateBy(StpUtil.getLoginIdAsLong());
        fileMapper.insert(fileEntity);

        log.info("File uploaded successfully: {}", objectName);
        return fileEntity;
    }

    @Override
    public FileEntity getFile(Long id) {
        FileEntity fileEntity = fileMapper.selectById(id);
        if (fileEntity == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "文件不存在");
        }
        return fileEntity;
    }

    @Override
    public PageResponse<FileEntity> pageFiles(PageRequest request) {
        Page<FileEntity> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<FileEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FileEntity::getDelFlag, Constants.Status.NOT_DELETED)
                .orderByDesc(FileEntity::getCreateTime);

        Page<FileEntity> result = fileMapper.selectPage(page, wrapper);
        return PageResponse.of(
                request.getPageNum(),
                request.getPageSize(),
                result.getTotal(),
                result.getRecords()
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteFile(Long id) {
        FileEntity fileEntity = getFile(id);
        minioTemplate.deleteFile(fileEntity.getBucketName(), fileEntity.getFileName());
        fileEntity.setDelFlag(Constants.Status.DELETED);
        fileMapper.updateById(fileEntity);
        log.info("File deleted: {}", id);
    }

    @Override
    public String getFileUrl(Long id) {
        FileEntity fileEntity = getFile(id);
        return fileEntity.getAccessUrl();
    }

    @Override
    public List<FileEntity> getFilesByBucket(String bucketName) {
        LambdaQueryWrapper<FileEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FileEntity::getBucketName, bucketName)
                .eq(FileEntity::getDelFlag, Constants.Status.NOT_DELETED)
                .orderByDesc(FileEntity::getCreateTime);
        return fileMapper.selectList(wrapper);
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf("."));
    }

    private String buildAccessUrl(String objectName) {
        String baseUrl = minioProperties.getAccessUrl();
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = minioProperties.getEndpoint();
        }
        return baseUrl + "/" + minioProperties.getBucketName() + "/" + objectName;
    }
}
