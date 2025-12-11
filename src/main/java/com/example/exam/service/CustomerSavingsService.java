package com.example.exam.service;

import com.example.exam.model.CustomerSavings;
import com.example.exam.repository.CustomerSavingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerSavingsService {

    private final CustomerSavingsRepository repo;

    @Autowired   // DI requirement
    public CustomerSavingsService(CustomerSavingsRepository repo) {
        this.repo = repo;
    }

    public List<CustomerSavings> findAll() { return repo.findAll(); }

    public CustomerSavings save(CustomerSavings cs) { return repo.save(cs); }

    public CustomerSavings findById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void deleteById(Long id) { repo.deleteById(id); }

    public boolean customerNumberExists(Integer num) {
        return repo.existsByCustomerNumber(num);
    }
}
