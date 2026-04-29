package org.example.file_upload.controller;


import lombok.RequiredArgsConstructor;
import org.example.file_upload.model.entity.FileMetaData;
import org.example.file_upload.model.response.ApiResponse;
import org.example.file_upload.service.FileService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;


@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/files")
public class FileController {
    private  final FileService fileService;

    @PostMapping(value = "/file-upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<FileMetaData>> uploadFile(@RequestParam("file") MultipartFile file){
            FileMetaData fileData = fileService.uploadFile(file);
            return ResponseEntity.status(HttpStatus.CREATED).body(
                    new ApiResponse<>(true,"File uploaded successfully",HttpStatus.CREATED,fileData,null)
            );

    }

    @GetMapping("/preview-file/{file-name}")
    public ResponseEntity<Resource> getFileByFileName(@PathVariable("file-name") String fileName){
        Resource data = fileService.getFileByFileName(fileName);
        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.IMAGE_PNG)
                .body(data);
    }

    @GetMapping("/download-file/{file-name}")
    public ResponseEntity<Resource> downloadFileByFileName(@PathVariable("file-name") String fileName){
        Resource downloadFile = fileService.getFileByFileName(fileName);
        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header("Content-Disposition", "attachment; filename=\"" + fileName + "\"")
                .body(downloadFile);
    }
}
