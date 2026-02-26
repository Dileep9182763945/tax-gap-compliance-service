package com.advintek.rule;

import org.springframework.stereotype.Component;

import com.advintek.domain.RuleEntity;
import com.advintek.domain.TransactionEntity;
import com.advintek.enums.TransactionType;

@Component
public class RefundValidationRule implements TaxRule {

    @Override
    public boolean supports(String ruleName) {
        return "REFUND_VALIDATION".equals(ruleName);
    }

    @Override
    public String execute(TransactionEntity transaction,
                          RuleEntity rule) {

        if (transaction.getTransactionType() == TransactionType.REFUND &&
            transaction.getAmount().signum() > 0) {

            return "Refund amount exceeds original sale";
        }
        return null;
    }
}