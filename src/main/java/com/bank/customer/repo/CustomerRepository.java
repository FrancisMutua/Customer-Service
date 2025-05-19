package com.bank.customer.repo;

import com.bank.customer.entity.Customer;
import org.springframework.data.jpa.repository.*;

// Repository: CustomerRepository.java
public interface CustomerRepository extends JpaRepository<Customer, String>, JpaSpecificationExecutor<Customer> {
}
