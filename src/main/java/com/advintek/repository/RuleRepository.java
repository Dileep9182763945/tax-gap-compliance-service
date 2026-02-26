package com.advintek.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advintek.domain.RuleEntity;

public interface RuleRepository extends JpaRepository<RuleEntity, Long> {
    List<RuleEntity> findByEnabledTrue();
}