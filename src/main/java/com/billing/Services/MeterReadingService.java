package com.billing.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.billing.DTO.MeterReadingDto;
import com.billing.Entities.MeterReadingBill;
import com.billing.Repositories.MeterReadingRepo;

@Service
public class MeterReadingService {

    @Autowired
    private MeterReadingRepo meterReadingRepo;

    public MeterReadingBill saveMeterReading(MeterReadingDto meterReadingDto) {

        int perUnitAmount = 22;
        int gstAmount = 70;

        MeterReadingBill meterReadingBill = MeterReadingBill.builder()
            .meterNumber(meterReadingDto.getMeterNumber())
            .holderName(meterReadingDto.getHolderName())
            .month(meterReadingDto.getMonth())
            .year(meterReadingDto.getYear())
            .unit(meterReadingDto.getUnit())
            .gst(gstAmount)
            .unitAmount(perUnitAmount)
            .paymentMode("")
            .paymentStatus("Pending")
            .paymentDate(null)
            .amount(gstAmount + (perUnitAmount * meterReadingDto.getUnit()))
            .build();

        return meterReadingBill;
    }

    public MeterReadingBill saveMeterReadingDB(MeterReadingBill meterReading) {
        return meterReadingRepo.save(meterReading);
    }

    public List<MeterReadingBill> getAllMeterReading() {
        return meterReadingRepo.findAll(Sort.by(Direction.DESC, "id"));
    }
}
