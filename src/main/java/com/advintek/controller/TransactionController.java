package com.advintek.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.advintek.dto.TransactionRequest;
import com.advintek.dto.TransactionUploadResponse;
import com.advintek.service.TransactionIngestionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionIngestionService service;

    public TransactionController(TransactionIngestionService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public List<TransactionUploadResponse> upload(@RequestBody List<TransactionRequest> requests) {
        return service.ingest(requests);
    }
}
