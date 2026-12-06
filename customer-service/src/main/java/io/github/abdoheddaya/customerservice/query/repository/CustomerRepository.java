package io.github.abdoheddaya.customerservice.query.repository;

import io.github.abdoheddaya.customerservice.query.entities.Customer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, String> {

}