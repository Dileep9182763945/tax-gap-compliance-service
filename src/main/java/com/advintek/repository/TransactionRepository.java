package com.advintek.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.advintek.domain.TransactionEntity;
import com.advintek.dto.CustomerTaxSummary;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
	
	@Query(value = """
			SELECT
			    t.customer_id AS customerId,
			    SUM(t.amount) AS totalAmount,
			    SUM(t.reported_tax) AS totalReportedTax,
			    SUM(tc.expected_tax) AS totalExpectedTax,
			    SUM(tc.tax_gap) AS totalTaxGap,
			    100 - (
			        SUM(CASE WHEN tc.compliance_status != 'COMPLIANT' THEN 1 ELSE 0 END)
			        / COUNT(*) * 100
			    ) AS complianceScore
			FROM transactions t
			JOIN tax_computation tc
			    ON t.transaction_id = tc.transaction_id
			GROUP BY t.customer_id
			""", nativeQuery = true)
			List<CustomerTaxSummary> getCustomerTaxSummary();
}
