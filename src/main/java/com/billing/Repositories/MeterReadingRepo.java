package com.billing.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.billing.Entities.MeterReadingBill;

@Repository
public interface MeterReadingRepo extends JpaRepository<MeterReadingBill, Long> {

}
