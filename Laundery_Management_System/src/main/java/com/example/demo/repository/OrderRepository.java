package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Order;

import java.util.List;

	public interface OrderRepository extends JpaRepository<Order , Long> {
		List<Order> findByStatusIgnoreCase(String status);

	    List<Order> findByCustomerNameIgnoreCase(String name);

	    List<Order> findByPhone(String phone);            
	}

