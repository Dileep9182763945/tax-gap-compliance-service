package com.advintek.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.advintek.domain.ExceptionEntity;
import com.advintek.dto.ExceptionSeverityCount;
import com.advintek.enums.RuleSeverity;

public interface ExceptionRepository
        extends JpaRepository<ExceptionEntity, Long> {
	List<ExceptionEntity> findByCustomerId(String customerId);

    List<ExceptionEntity> findBySeverity(RuleSeverity severity);

    List<ExceptionEntity> findByRuleName(String ruleName);

    List<ExceptionEntity> findByCustomerIdAndSeverity(
            String customerId, RuleSeverity severity);
    
    @Query(value = """
    		SELECT severity, COUNT(*) as count
    		FROM exceptions
    		GROUP BY severity
    		""", nativeQuery = true)
    		List<ExceptionSeverityCount> getExceptionCountBySeverity();
}