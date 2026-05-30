package com.hostel.hms.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_number", nullable = false, unique = true, length = 20)
    private String roomNumber;

    @Column(nullable = false, length = 20)
    private String floor;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "current_occupancy")
    private Integer currentOccupancy;

    @Column(nullable = false, length = 50)
    private String type; // e.g. SINGLE, DOUBLE, AC, NON_AC

    @Column(name = "price_per_month", nullable = false)
    private BigDecimal pricePerMonth;

    @Column(length = 20)
    private String status; // AVAILABLE, FULL, MAINTENANCE

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (currentOccupancy == null) {
            currentOccupancy = 0;
        }
        if (status == null) {
            status = "AVAILABLE";
        }
    }
}
