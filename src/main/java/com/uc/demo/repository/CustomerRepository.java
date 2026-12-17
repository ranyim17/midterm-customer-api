package com.uc.demo.repository;

import com.uc.demo.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();
    private int currentId = 1;

    public List<Customer> findAll() {
        return customers;
    }

    public Optional<Customer> findById(Integer id) {
        return customers.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(currentId++);
            customers.add(customer);
            return customer;
        }
        deleteById(customer.getId());
        customers.add(customer);
        return customer;
    }

    public boolean deleteById(Integer id) {
        return customers.removeIf(c -> c.getId().equals(id));
    }
}