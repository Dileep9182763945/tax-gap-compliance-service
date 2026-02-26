package com.advintek.rule;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.advintek.domain.RuleEntity;
import com.advintek.domain.TransactionEntity;
import com.advintek.rule.HighValueTransactionRule;

class HighValueTransactionRuleTest {

    @Test
    void shouldTriggerHighValueRule() {

        HighValueTransactionRule rule =
                new HighValueTransactionRule();

        RuleEntity entity = new RuleEntity();
        entity.setRuleName("HIGH_VALUE_TXN");
        entity.setConfigJson("{\"threshold\":1000}");

        TransactionEntity txn = new TransactionEntity();
        txn.setAmount(new BigDecimal("5000"));

        String result = rule.execute(txn, entity);

        assertNotNull(result);
    }
}