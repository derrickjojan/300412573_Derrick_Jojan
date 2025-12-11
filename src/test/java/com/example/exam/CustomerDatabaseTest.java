package com.example.exam;

import com.example.exam.model.CustomerSavings;
import com.example.exam.repository.CustomerSavingsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CustomerDatabaseTest {

    @Autowired
    private CustomerSavingsRepository repo;

    @Test
    void testAddCustomer() {
        CustomerSavings cs = new CustomerSavings();
        cs.setCustomerNumber(101);
        cs.setCustomerName("John Doe");
        cs.setCustomerDeposit(500.0);
        cs.setNumberOfYears(5);
        cs.setSavingsType("Savings-Regular");

        CustomerSavings saved = repo.save(cs);

        assertNotNull(saved.getId());     // DB assigned ID
        assertEquals(101, saved.getCustomerNumber());
    }

    @Test
    void testUpdateCustomer() {
        CustomerSavings cs = new CustomerSavings();
        cs.setCustomerNumber(202);
        cs.setCustomerName("Alice");
        cs.setCustomerDeposit(1000.0);
        cs.setNumberOfYears(2);
        cs.setSavingsType("Savings-Deluxe");

        CustomerSavings saved = repo.save(cs);

        saved.setCustomerName("Alice Updated");
        saved.setCustomerDeposit(1500.0);

        CustomerSavings updated = repo.save(saved);

        assertEquals("Alice Updated", updated.getCustomerName());
        assertEquals(1500.0, updated.getCustomerDeposit());
    }

    @Test
    void testDeleteCustomer() {
        CustomerSavings cs = new CustomerSavings();
        cs.setCustomerNumber(303);
        cs.setCustomerName("Bob");
        cs.setCustomerDeposit(700.0);
        cs.setNumberOfYears(3);
        cs.setSavingsType("Savings-Regular");

        CustomerSavings saved = repo.save(cs);

        repo.delete(saved);

        Optional<CustomerSavings> check = repo.findById(saved.getId());

        assertTrue(check.isEmpty());
    }
}
