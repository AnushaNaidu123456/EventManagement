package com.example.eventmanagement.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Reviews {
    @Id
  private Integer  review_id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
  @ManyToOne
  @JoinColumn(name = "event_id")
  private Events events;
  private Integer rating;
  private  String feedback;
  private LocalDateTime review_date;



}
