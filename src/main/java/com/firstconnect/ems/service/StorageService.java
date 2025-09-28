package com.firstconnect.ems.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class StorageService {
    private final Path root;

    public StorageService(@Value("${file.storage-root:./uploads}") String rootDir) throws IOException {
        this.root = Paths.get(rootDir).toAbsolutePath().normalize();
        Files.createDirectories(this.root);
    }

    public String store(MultipartFile file, String folder) throws IOException {
        if (file == null || file.isEmpty()) return null;
        Path dir = root.resolve(folder);
        Files.createDirectories(dir);
        String filename = UUID.randomUUID() + "-" + file.getOriginalFilename();
        Path target = dir.resolve(filename);
        file.transferTo(target.toFile());
        return target.toString();
    }
}
