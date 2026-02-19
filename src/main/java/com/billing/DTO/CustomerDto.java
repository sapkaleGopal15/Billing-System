package com.billing.DTO;

import java.math.BigInteger;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerDto {

    @NotBlank(message = "please enter first name")
    private String fName;

    @NotBlank(message = "please enter middle name")
    private String mName;

    @NotBlank(message = "please enter last name")
    private String lName;

    @NotBlank(message = "please enter meter number")
    @Column(unique = true)
    private String meterNumber;

    @NotNull(message = "please enter mobile number")
    private BigInteger contact;

    @NotNull(message = "please enter addhar number")
    private BigInteger adhar;

    @NotBlank(message = "please enter nagar name")
    private String address;

    @NotBlank(message = "please enter stete")
    private String state;

    @NotBlank(message = "please enter district")
    private String district;

    @NotBlank(message = "please enter sub district")
    private String subDistrict;

    @NotBlank(message = "please enter village")
    private String village;

    @NotNull(message = "please enter area pincode")
    private Integer pincode;
}
