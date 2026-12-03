package com.example.eventmanagement.Controller;

import com.example.eventmanagement.Entity.Coupon;
import com.example.eventmanagement.Service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coupon")
public class CouponController {
    @Autowired
    CouponService couponService;

    @PostMapping("/insertmany")
    public List<Coupon> insertmany(@RequestBody List<Coupon> coupons)
    {
        return couponService.insertmany(coupons);
    }

    @GetMapping("/fetchall")
    public List<Coupon> fetch()
    {
        return couponService.fetch();
    }

    @GetMapping("/fetch/{id}")
    public Coupon fetchbyid(@PathVariable Integer id)
    {
        return couponService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Coupon update(@RequestBody Coupon coupon,@PathVariable Integer id)
    {
        return couponService.update(coupon,id);
    }

    @DeleteMapping("/delete/{id}")
    public Coupon deletebyid(@PathVariable Integer id)
    {
        return couponService.deletebyid(id);
    }

}
