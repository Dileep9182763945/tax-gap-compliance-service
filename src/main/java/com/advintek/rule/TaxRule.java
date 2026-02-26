package com.advintek.rule;

import com.advintek.domain.RuleEntity;
import com.advintek.domain.TransactionEntity;

public interface TaxRule {

    boolean supports(String ruleName);

    String execute(TransactionEntity transaction,
                   RuleEntity rule);
}