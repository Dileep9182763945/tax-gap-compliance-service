package com.advintek.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.advintek.dto.CustomerTaxSummary;
import com.advintek.dto.ExceptionSeverityCount;
import com.advintek.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/customer-summary")
    public List<CustomerTaxSummary> customerSummary() {
        return service.getCustomerSummary();
    }

    @GetMapping("/exception-summary")
    public List<ExceptionSeverityCount> exceptionSummary() {
        return service.getExceptionSeveritySummary();
    }
}