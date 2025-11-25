package com.chatapp.realtimechat.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.file.*;

@Controller
public class FileController {
    private final Path uploadDir = Paths.get("uploads");
    public FileController() throws IOException { Files.createDirectories(uploadDir); }

    @PostMapping("/upload")
    @ResponseBody
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) throws IOException {
        String filename = System.currentTimeMillis()+"_"+file.getOriginalFilename();
        Path dest = uploadDir.resolve(filename);
        try(InputStream in = file.getInputStream()){
            Files.copy(in,dest, StandardCopyOption.REPLACE_EXISTING);
        }
        return ResponseEntity.ok("/uploads/"+filename);
    }
}
