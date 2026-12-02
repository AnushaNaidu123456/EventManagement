package com.example.eventmanagement.Repository;

import com.example.eventmanagement.Entity.Event_Offers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Event_OffersRepository extends JpaRepository<Event_Offers,Integer> {

}
