package com.advintek.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.advintek.domain.RuleEntity;
import com.advintek.domain.TransactionEntity;
import com.advintek.repository.RuleRepository;
import com.advintek.rule.TaxRule;

@Service
public class RuleEngineService {

    private final RuleRepository ruleRepository;
    private final List<TaxRule> rules;
    private final ExceptionService exceptionService;
    private final AuditLogService auditLogService;

    public RuleEngineService(RuleRepository ruleRepository,
                             List<TaxRule> rules,
                             ExceptionService exceptionService,
                             AuditLogService auditLogService) {
        this.ruleRepository = ruleRepository;
        this.rules = rules;
        this.exceptionService = exceptionService;
        this.auditLogService = auditLogService;
    }

    public void execute(TransactionEntity transaction) {

        List<RuleEntity> activeRules = ruleRepository.findByEnabledTrue();

        for (RuleEntity rule : activeRules) {

            for (TaxRule taxRule : rules) {

                if (taxRule.supports(rule.getRuleName())) {

                    String result =
                            taxRule.execute(transaction, rule);

                    auditLogService.log(
                            "RULE_EXECUTION",
                            transaction.getTransactionId(),
                            "{\"rule\":\"" + rule.getRuleName() + "\"}"
                    );

                    if (result != null) {
                        exceptionService.create(transaction, rule, result);
                    }
                }
            }
        }
    }
}