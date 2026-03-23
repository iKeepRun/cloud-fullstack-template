package com.example.oss.controller;

import com.example.common.BusinessException;
import com.example.common.Constants;
import com.example.common.GlobalResult;
import com.example.common.ResultCode;
import com.example.common.annotation.RepeatSubmit;
import com.example.common.request.PageRequest;
import com.example.common.response.PageResponse;
import com.example.oss.MinioTemplate;
import com.example.oss.entity.FileEntity;
import com.example.oss.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/oss/file")
@RequiredArgsConstructor
@Tag(name = "文件管理")
public class FileController {

    private final FileService fileService;
    private final MinioTemplate minioTemplate;

    @PostMapping("/upload")
    @Operation(summary = "文件上传")
    @RepeatSubmit(expireTime = 3000)
    public GlobalResult<FileEntity> upload(@RequestParam("file") MultipartFile file) {
        validateFile(file);
        try {
            byte[] data = file.getBytes();
            FileEntity result = fileService.uploadFile(data, file.getOriginalFilename(),
                    file.getOriginalFilename(), file.getContentType());
            return GlobalResult.success(result);
        } catch (Exception e) {
            log.error("File upload failed", e);
            return GlobalResult.fail("文件上传失败");
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取文件信息")
    public GlobalResult<FileEntity> getFile(@PathVariable Long id) {
        return GlobalResult.success(fileService.getFile(id));
    }

    @GetMapping("/{id}/download")
    @Operation(summary = "下载文件")
    public ResponseEntity<InputStreamResource> download(@PathVariable Long id) {
        FileEntity fileEntity = fileService.getFile(id);
        InputStream stream = minioTemplate.getFile(fileEntity.getBucketName(), fileEntity.getFileName());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileEntity.getOriginalName() + "\"")
                .contentType(MediaType.parseMediaType(fileEntity.getFileType()))
                .body(new InputStreamResource(stream));
    }

    @GetMapping("/{id}/url")
    @Operation(summary = "获取文件访问URL")
    public GlobalResult<String> getFileUrl(@PathVariable Long id) {
        return GlobalResult.success(fileService.getFileUrl(id));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询文件")
    public GlobalResult<PageResponse<FileEntity>> pageFiles(PageRequest request) {
        return GlobalResult.success(fileService.pageFiles(request));
    }

    @GetMapping("/bucket/{bucketName}")
    @Operation(summary = "根据存储桶查询文件")
    public GlobalResult<List<FileEntity>> getFilesByBucket(@PathVariable String bucketName) {
        return GlobalResult.success(fileService.getFilesByBucket(bucketName));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除文件")
    public GlobalResult<Void> deleteFile(@PathVariable Long id) {
        fileService.deleteFile(id);
        return GlobalResult.success();
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException(ResultCode.VALIDATE_FAILED, "文件不能为空");
        }
        if (file.getSize() > Constants.File.MAX_FILE_SIZE) {
            throw new BusinessException(ResultCode.VALIDATE_FAILED, "文件大小不能超过10MB");
        }
        String extension = getFileExtension(file.getOriginalFilename());
        List<String> allowedExtensions = Arrays.asList(Constants.File.ALLOWED_EXTENSIONS);
        if (!allowedExtensions.contains(extension.toLowerCase().replace(".", ""))) {
            throw new BusinessException(ResultCode.VALIDATE_FAILED, "不支持的文件类型");
        }
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }
}
