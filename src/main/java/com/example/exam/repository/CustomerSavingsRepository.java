package com.example.exam.repository;

import com.example.exam.model.CustomerSavings;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerSavingsRepository extends JpaRepository<CustomerSavings, Long> {

    boolean existsByCustomerNumber(Integer customerNumber);
}
