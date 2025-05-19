package com.bank.customer.specification;

import com.bank.customer.entity.Customer;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class CustomerSpecifications {
    public static Specification<Customer> nameContains(String name) {
        return (root, query, builder) -> name == null ? null :
                builder.or(
                        builder.like(builder.lower(root.get("firstName")), "%" + name.toLowerCase() + "%"),
                        builder.like(builder.lower(root.get("lastName")), "%" + name.toLowerCase() + "%"),
                        builder.like(builder.lower(root.get("otherName")), "%" + name.toLowerCase() + "%")
                );
    }

    public static Specification<Customer> createdBetween(LocalDateTime start, LocalDateTime end) {
        return (root, query, builder) -> {
            if (start != null && end != null) return builder.between(root.get("createdAt"), start, end);
            else return null;
        };
    }
}
