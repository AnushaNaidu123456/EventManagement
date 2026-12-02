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

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event_Offers {
    @Id
    private Integer offer_id;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Events events;
    @ManyToOne
    @JoinColumn(name = "coupon_id")
    private Coupon coupon;

    private String offer_type;
    private BigDecimal discount_value;
    private LocalDate start_date;
    private LocalDate end_date;
    private String description;
    private  String status;

}
