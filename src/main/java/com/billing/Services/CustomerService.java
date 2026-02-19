package com.billing.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.billing.DTO.CustomerDto;
import com.billing.DTO.MeterReadingDto;
import com.billing.Entities.Customer;
import com.billing.Repositories.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public Boolean saveCustomer(CustomerDto customerDto) {

        Customer customer = Customer.builder()

            .name(customerDto.getFName() + " " + customerDto.getMName() + " " + customerDto.getLName())
            .contact(customerDto.getContact())
            .meterNumber(customerDto.getMeterNumber())
            .adhar(customerDto.getAdhar())
            .address(customerDto.getAddress())
            .state(customerDto.getState())
            .district(customerDto.getDistrict())
            .subDistrict(customerDto.getSubDistrict())
            .village(customerDto.getVillage())
            .pincode(customerDto.getPincode())
            .build();

        Customer savedCustomer = customerRepo.save(customer);

        if (ObjectUtils.isEmpty(savedCustomer)) {
            return false;
        } else {
            return true;
        }
    }

    public List<Customer> findAllCustomers() {
        return customerRepo.findAll(Sort.by(Direction.DESC, "id"));
    }

    public void deleteById(Long id) {
        customerRepo.deleteById(id);
    }

    public Customer getCustomerById(Long id) {
        Customer customer = customerRepo.findById(id).orElse(null);
        return customer;
    }

    public Boolean updateCustomer(Customer customer) {
    
        Customer updatedCustomer = customerRepo.save(customer);

        if (ObjectUtils.isEmpty(updatedCustomer)) {
            return false;
        } else {
            return true;
        }
    }

    public Boolean findByMeterNumber(String meterNumber) {
        Customer customer2 = customerRepo.findByMeterNumber(meterNumber);
        if (ObjectUtils.isEmpty(customer2)) {
            return true;
        } else {
            return false;
        }
    }

    public Customer findByMeterNumberCustomer(MeterReadingDto meterReadingDto) {
        Customer customer2 = customerRepo.findByMeterNumber(meterReadingDto.getMeterNumber());
        return customer2;
    }

    public Boolean findByMeterNumberDto(CustomerDto customerDto) {
        Customer customer = customerRepo.findByMeterNumber(customerDto.getMeterNumber());
        if (ObjectUtils.isEmpty(customer)) {
            return true;
        } else {
            return false;
        }
    }
}
