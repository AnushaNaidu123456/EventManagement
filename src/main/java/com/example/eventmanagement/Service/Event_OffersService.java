package com.example.eventmanagement.Service;

import com.example.eventmanagement.Entity.Coupon;
import com.example.eventmanagement.Entity.Event_Offers;
import com.example.eventmanagement.Repository.Event_OffersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Event_OffersService {
    @Autowired
    Event_OffersRepository eventOffersRepository;

    public List<Event_Offers> insertall(List<Event_Offers> event_offers) {
        return eventOffersRepository.saveAll(event_offers);
    }

    public List<Event_Offers> fetch() {
        return eventOffersRepository.findAll();
    }

    public Event_Offers fetchbyid(Integer id) {
        return eventOffersRepository.findById(id).orElse(null);
    }


    public Event_Offers update(Event_Offers eventOffers, Integer id) {
        Event_Offers eventOffers1=eventOffersRepository.findById(id).orElse(null);
        if(eventOffers1!=null)
        {
            eventOffers1.setCoupon(eventOffers.getCoupon());
            eventOffers1.setDescription(eventOffers.getDescription());
            eventOffers1.setDiscount_value(eventOffers.getDiscount_value());
            eventOffers1.setEnd_date(eventOffers.getEnd_date());
            eventOffers1.setEvents(eventOffers.getEvents());
            eventOffers1.setOffer_type(eventOffers.getOffer_type());
            eventOffers1.setStart_date(eventOffers.getStart_date());
            eventOffers1.setStatus(eventOffers.getStatus());
            return eventOffersRepository.save(eventOffers1);
        }
        return null;
    }

    public Event_Offers delete(Integer id) {
        if(eventOffersRepository.existsById(id))
        {
            eventOffersRepository.deleteById(id);
        }
        return null;
    }
}
