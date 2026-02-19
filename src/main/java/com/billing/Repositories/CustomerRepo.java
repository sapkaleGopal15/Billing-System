package com.billing.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.billing.Entities.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long> {
    public Customer findByMeterNumber(String meterNumber);
}
