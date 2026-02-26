package com.advintek.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.advintek.dto.CustomerTaxSummary;
import com.advintek.dto.ExceptionSeverityCount;
import com.advintek.repository.ExceptionRepository;
import com.advintek.repository.TransactionRepository;

@Service
public class ReportService {

	private final TransactionRepository transactionRepository;
	private final ExceptionRepository exceptionRepository;

	public ReportService(TransactionRepository transactionRepository, ExceptionRepository exceptionRepository) {
		this.transactionRepository = transactionRepository;
		this.exceptionRepository = exceptionRepository;
	}

	public List<CustomerTaxSummary> getCustomerSummary() {
		return transactionRepository.getCustomerTaxSummary();
	}

	public long getTotalExceptions() {
		return exceptionRepository.count();
	}

	public List<ExceptionSeverityCount> getExceptionSeveritySummary() {
		return exceptionRepository.getExceptionCountBySeverity();
	}
}