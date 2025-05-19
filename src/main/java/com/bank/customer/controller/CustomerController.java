package com.bank.customer.controller;

import com.bank.customer.entity.Customer;
import com.bank.customer.repo.CustomerRepository;
import com.bank.customer.specification.CustomerSpecifications;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

// Controller: CustomerController.java
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping
    public Page<Customer> getCustomers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end,
            Pageable pageable
    ) {
        return customerRepository.findAll(Specification.where(
                CustomerSpecifications.nameContains(name)
        ), pageable);
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        customer.setCustomerId(UUID.randomUUID().toString());
        return customerRepository.save(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable String id, @RequestBody Customer update) {
        Customer customer = customerRepository.findById(id).orElseThrow();
        customer.setFirstName(update.getFirstName());
        customer.setLastName(update.getLastName());
        customer.setOtherName(update.getOtherName());
        return customerRepository.save(customer);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable String id) {
        customerRepository.deleteById(id);
    }
}
