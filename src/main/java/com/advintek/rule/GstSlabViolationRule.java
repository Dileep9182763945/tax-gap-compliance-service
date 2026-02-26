package com.advintek.rule;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.advintek.domain.RuleEntity;
import com.advintek.domain.TransactionEntity;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class GstSlabViolationRule implements TaxRule {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public boolean supports(String ruleName) {
        return "GST_SLAB_VIOLATION".equals(ruleName);
    }

    @Override
    public String execute(TransactionEntity transaction,
                          RuleEntity rule) {

        try {
            JsonNode node = mapper.readTree(rule.getConfigJson());
            BigDecimal slabThreshold =
                    new BigDecimal(node.get("slabThreshold").asText());
            BigDecimal minRate =
                    new BigDecimal(node.get("minimumTaxRate").asText());

            if (transaction.getAmount().compareTo(slabThreshold) > 0 &&
                transaction.getTaxRate().compareTo(minRate) < 0) {

                return "GST slab violation detected";
            }
        } catch (Exception e) {
            return "Rule configuration error";
        }

        return null;
    }
}