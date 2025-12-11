package com.example.exam.controller;

import com.example.exam.model.CustomerSavings;
import com.example.exam.model.ProjectionRow;
import com.example.exam.service.CustomerSavingsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CustomerSavingsController {

    private final CustomerSavingsService service;

    public CustomerSavingsController(CustomerSavingsService service) {
        this.service = service;
    }

    // MAIN LIST PAGE
    @GetMapping("/")
    public String listAll(Model model) {
        model.addAttribute("customers", service.findAll());
        return "index";
    }

    // ADD FORM
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("customer", new CustomerSavings());
        model.addAttribute("savingsTypes",
                List.of("Savings-Deluxe", "Savings-Regular"));
        return "add";
    }

    // HANDLE ADD
    @PostMapping("/add")
    public String processAdd(@ModelAttribute("customer") CustomerSavings cs,
                             Model model) {

        if (service.customerNumberExists(cs.getCustomerNumber())) {
            model.addAttribute("customer", cs);
            model.addAttribute("savingsTypes",
                    List.of("Savings-Deluxe", "Savings-Regular"));
            model.addAttribute("errorMessage",
                    "The record you are trying to add is already existing. Choose a different customer number");
            return "add";
        }

        service.save(cs);
        return "redirect:/";
    }

    // EDIT FORM
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        CustomerSavings cs = service.findById(id);
        model.addAttribute("customer", cs);
        model.addAttribute("savingsTypes",
                List.of("Savings-Deluxe", "Savings-Regular"));
        return "edit";
    }

    // HANDLE EDIT
    @PostMapping("/edit/{id}")
    public String processEdit(@PathVariable Long id,
                              @ModelAttribute("customer") CustomerSavings cs) {
        cs.setId(id);
        service.save(cs);
        return "redirect:/";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }

    // PROJECTED INVESTMENT
    @GetMapping("/project/{id}")
    public String projected(@PathVariable Long id, Model model) {
        CustomerSavings cs = service.findById(id);

        double rate = cs.getSavingsType().equalsIgnoreCase("Savings-Deluxe") ?
                0.15 : 0.10;

        double starting = cs.getCustomerDeposit();
        List<ProjectionRow> rows = new ArrayList<>();

        for (int year = 1; year <= cs.getNumberOfYears(); year++) {
            double interest = starting * rate;
            double ending = starting + interest;
            rows.add(new ProjectionRow(year, starting, interest, ending));
            starting = ending;
        }

        model.addAttribute("customer", cs);
        model.addAttribute("rows", rows);
        return "projected";
    }
}
