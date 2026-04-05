package com.zorvyn.finance.dto;

import com.zorvyn.finance.enums.RecordType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonthlyTrendDTO {
    private Integer year;
    private Integer month;
    private RecordType type;
    private BigDecimal amount;

    public MonthlyTrendDTO(Integer year, Integer month, RecordType type, BigDecimal amount) {
        this.year = year;
        this.month = month;
        this.type = type;
        this.amount = amount;
    }
}
