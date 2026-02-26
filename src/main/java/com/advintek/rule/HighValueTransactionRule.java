package com.advintek.rule;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.advintek.domain.RuleEntity;
import com.advintek.domain.TransactionEntity;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class HighValueTransactionRule implements TaxRule {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public boolean supports(String ruleName) {
        return "HIGH_VALUE_TXN".equals(ruleName);
    }

    @Override
    public String execute(TransactionEntity transaction,
                          RuleEntity rule) {

        try {
            JsonNode node = mapper.readTree(rule.getConfigJson());
            BigDecimal threshold =
                    new BigDecimal(node.get("threshold").asText());

            if (transaction.getAmount().compareTo(threshold) > 0) {
                return "Transaction amount exceeds high-value threshold";
            }
        } catch (Exception e) {
            return "Rule configuration error";
        }

        return null; // PASS
    }
}