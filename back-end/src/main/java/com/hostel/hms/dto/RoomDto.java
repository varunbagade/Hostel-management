package com.hostel.hms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RoomDto {
    private Long id;
    private String roomNumber;
    private String floor;
    private Integer capacity;
    private Integer currentOccupancy;
    private String type;
    private BigDecimal pricePerMonth;
    private String status;
}
