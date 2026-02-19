package com.billing.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MeterReadingDto {

    @NotBlank(message = "Enter meter number")
    private String meterNumber;

    @NotBlank(message = "Enter meter holder name")
    private String holderName;

    @NotBlank(message = "Month is required")
    private String month;

    @NotNull(message = "Year is required")
    private Integer year;

    @NotNull(message = "Month of unit is required")
    private Integer unit;
}
