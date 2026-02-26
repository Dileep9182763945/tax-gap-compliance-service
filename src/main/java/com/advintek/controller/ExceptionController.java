package com.advintek.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.advintek.domain.ExceptionEntity;
import com.advintek.enums.RuleSeverity;
import com.advintek.service.ExceptionService;

@RestController
@RequestMapping("/api/exceptions")
public class ExceptionController {

    private final ExceptionService service;

    public ExceptionController(ExceptionService service) {
        this.service = service;
    }

    @GetMapping
    public List<ExceptionEntity> getExceptions(
            @RequestParam(required = false) String customerId,
            @RequestParam(required = false) RuleSeverity severity,
            @RequestParam(required = false) String ruleName) {

        return service.getExceptions(customerId, severity, ruleName);
    }
}