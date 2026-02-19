package com.billing.Entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Entity
public class MeterReadingBill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String meterNumber;

    private String holderName;

    private String month;

    private Integer year;

    private Integer unit;

    private Integer unitAmount;

    private Integer gst;

    private Integer amount;

    private String paymentMode;

    private String paymentStatus;

    private LocalDate paymentDate;
}
