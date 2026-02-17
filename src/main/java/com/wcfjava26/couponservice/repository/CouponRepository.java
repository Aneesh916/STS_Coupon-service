package com.wcfjava26.couponservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wcfjava26.couponservice.dto.Coupon;
@Repository
public interface CouponRepository extends JpaRepository<Coupon, Integer> {

}
