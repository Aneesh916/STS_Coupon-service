package com.wcfjava26.couponservice.service;

import java.util.List;

import com.wcfjava26.couponservice.dto.Coupon;

public interface CouponService {
	Coupon saveCoupon(Coupon coupon);
	List<Coupon> findAllCoupon();
	Coupon findCouponByID(int id);
	Coupon updateCouponbyID(int id);
	void deleteCouponByID(int id);
	
}
