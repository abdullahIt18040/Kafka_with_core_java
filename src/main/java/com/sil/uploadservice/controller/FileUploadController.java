package com.sil.uploadservice.controller;




import com.sil.uploadservice.producer.KafkaProducer;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    private final KafkaProducer kafkaProducer;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public FileUploadController(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/upload")

    public String uploadFile(@RequestParam("file") MultipartFile file,
                             @RequestParam("userId") String userId) throws IOException {

        File destFile = new File(uploadDir + File.separator + file.getOriginalFilename());
        file.transferTo(destFile);

        JSONObject metadata = new JSONObject();
        metadata.put("fileName", file.getOriginalFilename());
        metadata.put("path", destFile.getAbsolutePath());
        metadata.put("userId", userId);

        kafkaProducer.sendMessage(metadata.toString());

        return "File uploaded and event sent to Kafka topic: xlsx.incoming";
    }
}
