package com.example.eventmanagement.Controller;

import com.example.eventmanagement.Entity.Coupon;
import com.example.eventmanagement.Entity.Event_Offers;
import com.example.eventmanagement.Service.Event_OffersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventoffers")
public class Event_OffersController {
    @Autowired
    Event_OffersService eventOffersService;

    @PostMapping("/insertmany")
    public List<Event_Offers> insertall(@RequestBody List<Event_Offers> event_offers)
    {
        return eventOffersService.insertall(event_offers);
    }
    @GetMapping("/fetch")
    public List<Event_Offers> fetch()
    {
        return eventOffersService.fetch();
    }

    @GetMapping("/fetch/{id}")
    public Event_Offers fetchbyid(@PathVariable Integer id)
    {
        return eventOffersService.fetchbyid(id);
    }

    @PutMapping("/update/{id}")
    public Event_Offers update(@RequestBody Event_Offers event_offers,@PathVariable Integer id)
    {
        return eventOffersService.update(event_offers,id);
    }

    @DeleteMapping("delete/{id}")
    public Event_Offers delete(@PathVariable Integer id)
    {
        return eventOffersService.delete(id);
    }
}
