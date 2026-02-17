package com.wcfjava26.couponservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableDiscoveryClient
@SpringBootApplication
public class CouponserviceAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(CouponserviceAppApplication.class, args);
	}

}
