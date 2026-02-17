package com.wcfjava26.couponservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wcfjava26.couponservice.dto.Coupon;
import com.wcfjava26.couponservice.repository.CouponRepository;

import jakarta.transaction.Transactional;
@Service
public class CouponServiceImpl implements CouponService {
	private CouponRepository repository;
	

	public CouponServiceImpl(CouponRepository repository) {
		super();
		this.repository = repository;
	}
	@Transactional
	@Override
	public Coupon saveCoupon(Coupon coupon) {
		// TODO Auto-generated method stub
		return repository.save(coupon);
	}

	@Override
	public List<Coupon> findAllCoupon() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public Coupon findCouponByID(int id) {
		// TODO Auto-generated method stub
		return repository.findById(id).get();
	}

	@Override
	public Coupon updateCouponbyID(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteCouponByID(int id) {
		// TODO Auto-generated method stub
		
	}

}
