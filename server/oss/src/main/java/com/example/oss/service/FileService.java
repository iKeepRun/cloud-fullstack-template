package com.example.oss.service;

import com.example.common.request.PageRequest;
import com.example.common.response.PageResponse;
import com.example.oss.entity.FileEntity;
import java.util.List;

public interface FileService {
    FileEntity uploadFile(byte[] data, String originalName, String fileName, String contentType);
    FileEntity getFile(Long id);
    PageResponse<FileEntity> pageFiles(PageRequest request);
    void deleteFile(Long id);
    String getFileUrl(Long id);
    List<FileEntity> getFilesByBucket(String bucketName);
}
