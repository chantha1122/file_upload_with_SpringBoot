package org.example.file_upload.service;

import org.example.file_upload.model.entity.FileMetaData;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {

    FileMetaData uploadFile(MultipartFile file);


    Resource getFileByFileName(String fileName);


}
