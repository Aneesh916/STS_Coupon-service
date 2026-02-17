package com.wcfjava26.couponservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wcfjava26.couponservice.dto.Coupon;
import com.wcfjava26.couponservice.service.CouponService;

@RequestMapping("/api/v1/coupons")
@RestController
public class CouponController {
	private CouponService service;

	public CouponController(@Autowired CouponService service) {
		super();
		this.service = service;
	}
	@PostMapping
	public Coupon saveCoupon(@RequestBody Coupon coupon) {
		return service.saveCoupon(coupon);
	}
	@GetMapping
	public List<Coupon> findAllCoupon(){
		return service.findAllCoupon();
	}
	@GetMapping("/{eid}")
	public Coupon findCouponByID(@PathVariable int eid) {
		return service.findCouponByID(eid);
	}
	
}
