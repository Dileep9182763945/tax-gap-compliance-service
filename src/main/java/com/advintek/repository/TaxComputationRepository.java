package com.advintek.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advintek.domain.TaxComputationEntity;

public interface TaxComputationRepository
        extends JpaRepository<TaxComputationEntity, Long> {
}