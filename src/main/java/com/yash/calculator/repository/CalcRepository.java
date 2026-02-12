package com.yash.calculator.repository;

import com.yash.calculator.model.Calculation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalcRepository extends JpaRepository<Calculation, Long> {
}