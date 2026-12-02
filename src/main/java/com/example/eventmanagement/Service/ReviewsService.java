package com.example.eventmanagement.Service;

import com.example.eventmanagement.Entity.Reviews;
import com.example.eventmanagement.Repository.ReviewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewsService {
    @Autowired
    ReviewsRepository reviewsRepository;

    public List<Reviews> insertmany(List<Reviews> reviews) {
        return reviewsRepository.saveAll(reviews);
    }

    public List<Reviews> fetch(Integer id) {
        return reviewsRepository.findAll();
    }

    public List<Reviews> fetchall() {
        return reviewsRepository.findAll();
    }

    public Reviews fetchbyid(Integer id) {
        return reviewsRepository.findById(id).orElse(null);
    }

    public Reviews update(Reviews reviews,Integer id) {
        Reviews reviews1=reviewsRepository.findById(id).orElse(null);
        if (reviews1!=null)
        {
            reviews1.setEvents(reviews.getEvents());
            reviews1.setFeedback(reviews.getFeedback());
            reviews1.setRating(reviews.getRating());
            reviews1.setReview_date(reviews.getReview_date());
            reviews1.setUser(reviews.getUser());
            return reviewsRepository.save(reviews1);
        }
        return null;
    }

    public Reviews delete(Integer id) {
        if (reviewsRepository.existsById(id))
        {
            reviewsRepository.deleteById(id);
        }
        return null;
    }
}
