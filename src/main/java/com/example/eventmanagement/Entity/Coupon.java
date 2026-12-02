package com.example.eventmanagement.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Coupon {
    @Id
    private Integer coupon_id;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Events events;
    private String coupon_code;
    private BigDecimal discount;
    private LocalDate expiry_date;

}
