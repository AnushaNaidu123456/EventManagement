package com.example.eventmanagement.Controller;

import com.example.eventmanagement.Entity.Reviews;
import com.example.eventmanagement.Service.ReviewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Reviews")
public class ReviewsController {
    @Autowired
    ReviewsService reviewsService;

    @PostMapping("/insertmany")
    public List<Reviews> insertmany(@RequestBody List<Reviews>reviews)
    {
        return reviewsService.insertmany(reviews);
    }

    @GetMapping("/fetch")
    public List<Reviews> fetchall()
    {
        return reviewsService.fetchall();
    }
    @GetMapping("/fetch/{id}")
    public Reviews fetchbyid(@PathVariable Integer id)
    {
        return reviewsService.fetchbyid(id);
    }

    @PutMapping("/update/{id}")
    public Reviews update(@RequestBody Reviews reviews,@PathVariable Integer id)
    {
        return reviewsService.update(reviews,id);
    }

    @DeleteMapping("delete/{id}")
    public Reviews delete(@PathVariable Integer id)
    {
        return reviewsService.delete(id);
    }
}
