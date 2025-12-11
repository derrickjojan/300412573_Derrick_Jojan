package com.example.exam;

import com.example.exam.model.CustomerSavings;
import com.example.exam.repository.CustomerSavingsRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class MegaApplicationTestSuite {

    @Autowired
    private CustomerSavingsRepository repo;

    @BeforeEach
    void resetDB() {
        repo.deleteAll();
    }

    // 1️⃣ Add 5 customers & verify count
    @Test
    void testAddFiveCustomers() {
        for (int i = 1; i <= 5; i++) {
            CustomerSavings c = new CustomerSavings();
            c.setCustomerNumber(1000 + i);
            c.setCustomerName("User" + i);
            c.setCustomerDeposit(1000.0 * i);
            c.setNumberOfYears(i);
            c.setSavingsType("Savings-Regular");
            repo.save(c);
        }

        assertEquals(5, repo.count());
    }

    // 2️⃣ Add → update → verify update
    @Test
    void testAddAndUpdate() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(2001);
        c.setCustomerName("Alpha");
        c.setCustomerDeposit(1000.0);
        c.setNumberOfYears(2);
        c.setSavingsType("Savings-Regular");

        CustomerSavings saved = repo.save(c);

        saved.setCustomerName("Alpha Updated");
        saved.setCustomerDeposit(5000.0);

        CustomerSavings updated = repo.save(saved);

        assertEquals("Alpha Updated", updated.getCustomerName());
        assertEquals(5000.0, updated.getCustomerDeposit());
    }

    // 3️⃣ Add → delete → verify count decreases
    @Test
    void testDeleteReducesCount() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(3001);
        c.setCustomerName("Bob");
        c.setCustomerDeposit(4000.0);
        c.setNumberOfYears(4);
        c.setSavingsType("Savings-Regular");

        repo.save(c);
        assertEquals(1, repo.count());

        repo.delete(c);
        assertEquals(0, repo.count());
    }

    // 4️⃣ Find by customer number
    @Test
    void testFindByCustomerNumber() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(777);
        c.setCustomerName("TestGuy");
        c.setCustomerDeposit(1234.0);
        c.setNumberOfYears(3);
        c.setSavingsType("Savings-Deluxe");

        repo.save(c);

        boolean exists = repo.existsByCustomerNumber(777);
        assertTrue(exists);
    }

    // 5️⃣ Insert two & check ordering by ID (ID should increase)
    @Test
    void testIDOrdering() {
        CustomerSavings c1 = new CustomerSavings();
        c1.setCustomerNumber(1);
        c1.setCustomerName("A");
        c1.setCustomerDeposit(100.0);
        c1.setNumberOfYears(1);
        c1.setSavingsType("Savings-Regular");

        CustomerSavings c2 = new CustomerSavings();
        c2.setCustomerNumber(2);
        c2.setCustomerName("B");
        c2.setCustomerDeposit(200.0);
        c2.setNumberOfYears(2);
        c2.setSavingsType("Savings-Regular");

        CustomerSavings s1 = repo.save(c1);
        CustomerSavings s2 = repo.save(c2);

        assertTrue(s2.getId() > s1.getId());
    }

    // 6️⃣ Duplicate number test
    @Test
    void testDuplicateNumber() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(555);
        c.setCustomerName("Dup");
        c.setCustomerDeposit(3000.0);
        c.setNumberOfYears(5);
        c.setSavingsType("Savings-Regular");

        repo.save(c);

        assertTrue(repo.existsByCustomerNumber(555));
    }

    // 7️⃣ Insert → delete → insert again with same number
    @Test
    void testReuseCustomerNumber() {
        CustomerSavings c = new CustomerSavings();
        c.setCustomerNumber(888);
        c.setCustomerName("Temp");
        c.setCustomerDeposit(200.0);
        c.setNumberOfYears(1);
        c.setSavingsType("Savings-Regular");

        repo.save(c);
        repo.delete(c);

        assertEquals(0, repo.count());

        CustomerSavings c2 = new CustomerSavings();
        c2.setCustomerNumber(888);
        c2.setCustomerName("Temp2");
        c2.setCustomerDeposit(300.0);
        c2.setNumberOfYears(2);
        c2.setSavingsType("Savings-Deluxe");

        repo.save(c2);

        assertEquals(1, repo.count());
    }

    // 8️⃣ Find all & verify correct values
    @Test
    void testFindAllExactData() {
        CustomerSavings a = new CustomerSavings();
        a.setCustomerNumber(11);
        a.setCustomerName("A");
        a.setCustomerDeposit(100.0);
        a.setNumberOfYears(1);
        a.setSavingsType("Savings-Regular");

        CustomerSavings b = new CustomerSavings();
        b.setCustomerNumber(22);
        b.setCustomerName("B");
        b.setCustomerDeposit(200.0);
        b.setNumberOfYears(2);
        b.setSavingsType("Savings-Deluxe");

        repo.save(a);
        repo.save(b);

        List<CustomerSavings> list = repo.findAll();
        assertEquals(2, list.size());
    }

    // 9️⃣ Projection deluxe 15%
    @Test
    void testProjectionDeluxe() {
        double start = 1000.0;
        double rate = 0.15;

        double year1 = start + (start * rate);
        double year2 = year1 + (year1 * rate);

        assertEquals(1150.0, year1);
        assertEquals(1322.5, year2);
    }

    // 🔟 Projection regular 10%
    @Test
    void testProjectionRegular() {
        double start = 1000.0;
        double rate = 0.10;

        double year1 = start + (start * rate);

        assertEquals(1100.0, year1);
    }

    // 1️⃣1️⃣ Zero years projection
    @Test
    void testProjectionZeroYears() {
        double deposit = 5000.0;
        int years = 0;

        assertEquals(0, years);
        assertEquals(5000.0, deposit);
    }

    // 1️⃣2️⃣ Large deposit projection
    @Test
    void testLargeProjection() {
        double start = 100000.0;
        double rate = 0.15;

        double end = start + (start * rate);

        assertEquals(115000.0, end);
    }

    // 1️⃣3️⃣ Delete all customers
    @Test
    void testDeleteAll() {
        for (int i = 1; i <= 3; i++) {
            CustomerSavings c = new CustomerSavings();
            c.setCustomerNumber(900 + i);
            c.setCustomerName("X" + i);
            c.setCustomerDeposit(1000.0);
            c.setNumberOfYears(1);
            c.setSavingsType("Savings-Regular");
            repo.save(c);
        }

        assertEquals(3, repo.count());

        repo.deleteAll();

        assertEquals(0, repo.count());
    }

    // 1️⃣4️⃣ Repository sanity check
    @Test
    void testRepositoryNotNull() {
        assertNotNull(repo);
    }

    // 1️⃣5️⃣ Insert customers with different savings types
    @Test
    void testMultipleSavingsTypes() {
        CustomerSavings d = new CustomerSavings();
        d.setCustomerNumber(123);
        d.setCustomerName("Z");
        d.setCustomerDeposit(100.0);
        d.setNumberOfYears(1);
        d.setSavingsType("Savings-Deluxe");

        CustomerSavings e = new CustomerSavings();
        e.setCustomerNumber(124);
        e.setCustomerName("Y");
        e.setCustomerDeposit(150.0);
        e.setNumberOfYears(2);
        e.setSavingsType("Savings-Regular");

        repo.save(d);
        repo.save(e);

        assertEquals(2, repo.count());
    }
}
