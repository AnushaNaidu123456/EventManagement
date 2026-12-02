package com.example.eventmanagement.Service;

import com.example.eventmanagement.Entity.Coupon;
import com.example.eventmanagement.Repository.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CouponService {
    @Autowired
    CouponRepository couponRepository;

    public  List<Coupon> insertmany(List<Coupon> coupons) {
        return couponRepository.saveAll(coupons);
    }

    public List<Coupon> fetch() {
        return couponRepository.findAll();
    }

    public Coupon fetchbyid(Integer id) {
        return couponRepository.findById(id).orElse(null);
    }

    public Coupon update(Coupon coupon, Integer id) {
       Coupon coupon1 =couponRepository.findById(id).orElse(null);
        if (coupon1!=null)
        {
            coupon1.setCoupon_code(coupon.getCoupon_code());
            coupon1.setDiscount(coupon.getDiscount());
            coupon1.setEvents(coupon.getEvents());
            coupon1.setExpiry_date(coupon.getExpiry_date());
            return couponRepository.save(coupon1);
        }
        return null;
    }

    public Coupon deletebyid(Integer id) {
        if(couponRepository.existsById(id))
        {
            couponRepository.deleteById(id);
        }
        return null;
    }
}
