package com.advintek.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.advintek.domain.ExceptionEntity;
import com.advintek.domain.RuleEntity;
import com.advintek.domain.TransactionEntity;
import com.advintek.enums.RuleSeverity;
import com.advintek.repository.ExceptionRepository;

@Service
public class ExceptionService {

	private final ExceptionRepository repository;

	public ExceptionService(ExceptionRepository repository) {
		this.repository = repository;
	}

	public void create(TransactionEntity txn, RuleEntity rule, String message) {

		ExceptionEntity ex = new ExceptionEntity();
		ex.setTransactionId(txn.getTransactionId());
		ex.setCustomerId(txn.getCustomerId());
		ex.setRuleName(rule.getRuleName());
		ex.setSeverity(rule.getSeverity());
		ex.setMessage(message);
		ex.setTimestamp(LocalDateTime.now());

		repository.save(ex);
	}

	public List<ExceptionEntity> getExceptions(String customerId, RuleSeverity severity, String ruleName) {

		if (customerId != null && severity != null) {
			return repository.findByCustomerIdAndSeverity(customerId, severity);
		}

		if (customerId != null) {
			return repository.findByCustomerId(customerId);
		}

		if (severity != null) {
			return repository.findBySeverity(severity);
		}

		if (ruleName != null) {
			return repository.findByRuleName(ruleName);
		}

		return repository.findAll();
	}
}
