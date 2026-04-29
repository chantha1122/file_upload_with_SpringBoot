package org.example.file_upload.service.impl;

import lombok.RequiredArgsConstructor;


import lombok.SneakyThrows;
import org.example.file_upload.model.entity.FileMetaData;
import org.example.file_upload.service.FileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {
//    for getting the path of the file
    @Value("${spring.file-upload-path}")
    private String pathName;

    @Override
    @SneakyThrows
    public FileMetaData uploadFile(MultipartFile file) {
        Path rootPath = Paths.get(pathName);
//        get the file name
        String fileName = file.getOriginalFilename();
//check if the file path exists
        if(!Files.exists(rootPath)){
            Files.createDirectories(rootPath);
        }

        fileName = UUID.randomUUID() + "." + StringUtils.getFilenameExtension(fileName);
//check if the file already exists
        Files.copy(file.getInputStream(), rootPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

        String fileUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/files/" + fileName)
                .toUriString();

        return FileMetaData.builder()
                .fileName(fileName)
                .fileUrl(fileUrl)
                .fileType(file.getContentType())
                .fileSize(file.getSize())
                .build();

    }

    @Override
    @SneakyThrows
    public Resource getFileByFileName(String fileName) {
        Path rootPath = Paths.get(pathName);
        return  new InputStreamResource(Files.newInputStream(rootPath.resolve(fileName)));
    }



}
