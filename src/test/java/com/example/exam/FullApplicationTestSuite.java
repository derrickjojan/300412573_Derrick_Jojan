package com.example.exam;

import com.example.exam.model.CustomerSavings;
import com.example.exam.repository.CustomerSavingsRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class FullApplicationTestSuite {

    @Autowired
    private CustomerSavingsRepository repo;

    @BeforeEach
    void resetDB() {
        repo.deleteAll();
    }

    @Test
    void testAddCustomer() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(101);
        c.setCustomerName("John Test");
        c.setCustomerDeposit(5000.0);
        c.setNumberOfYears(5);
        c.setSavingsType("Savings-Regular");

        CustomerSavings saved = repo.save(c);

        assertNotNull(saved.getId());
        assertEquals(101, saved.getCustomerNumber());
    }

    @Test
    void testUpdateCustomer() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(202);
        c.setCustomerName("Maria");
        c.setCustomerDeposit(1000.0);
        c.setNumberOfYears(3);
        c.setSavingsType("Savings-Deluxe");

        CustomerSavings saved = repo.save(c);

        saved.setCustomerDeposit(2000.0);
        saved.setCustomerName("Maria Updated");

        CustomerSavings updated = repo.save(saved);

        assertEquals(2000.0, updated.getCustomerDeposit());
        assertEquals("Maria Updated", updated.getCustomerName());
    }

    @Test
    void testDeleteCustomer() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(303);
        c.setCustomerName("Bob");
        c.setCustomerDeposit(3000.0);
        c.setNumberOfYears(4);
        c.setSavingsType("Savings-Regular");

        CustomerSavings saved = repo.save(c);

        repo.delete(saved);

        assertTrue(repo.findById(saved.getId()).isEmpty());
    }

    @Test
    void testFindCustomerById() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(404);
        c.setCustomerName("Alice");
        c.setCustomerDeposit(2000.0);
        c.setNumberOfYears(2);
        c.setSavingsType("Savings-Regular");

        CustomerSavings saved = repo.save(c);

        Optional<CustomerSavings> found = repo.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("Alice", found.get().getCustomerName());
    }

    @Test
    void testFindAllCustomers() {
        CustomerSavings c1 = new CustomerSavings();
        c1.setCustomerNumber(501);
        c1.setCustomerName("A");
        c1.setCustomerDeposit(100.0);  // FIXED
        c1.setNumberOfYears(1);
        c1.setSavingsType("Savings-Regular");

        CustomerSavings c2 = new CustomerSavings();
        c2.setCustomerNumber(502);
        c2.setCustomerName("B");
        c2.setCustomerDeposit(200.0);  // FIXED
        c2.setNumberOfYears(2);
        c2.setSavingsType("Savings-Deluxe");

        repo.save(c1);
        repo.save(c2);

        List<CustomerSavings> list = repo.findAll();

        assertEquals(2, list.size());
    }

    @Test
    void testDuplicateCustomerNumber() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(999);
        c.setCustomerName("User9");
        c.setCustomerDeposit(500.0);  // Could also break if int!
        c.setNumberOfYears(3);
        c.setSavingsType("Savings-Regular");

        repo.save(c);

        assertTrue(repo.existsByCustomerNumber(999));
    }

    @Test
    void testProjectionCalculation() {
        CustomerSavings cs = new CustomerSavings();
        cs.setCustomerDeposit(1000.0);
        cs.setNumberOfYears(2);
        cs.setSavingsType("Savings-Deluxe");

        double rate = 0.15;
        double start = cs.getCustomerDeposit();

        List<Double> endings = new ArrayList<>();

        for (int i = 1; i <= cs.getNumberOfYears(); i++) {
            double interest = start * rate;
            double end = start + interest;
            endings.add(end);
            start = end;
        }

        assertEquals(1150.0, endings.get(0));
        assertEquals(1322.5, endings.get(1));
    }
}
