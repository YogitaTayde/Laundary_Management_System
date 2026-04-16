package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.demo.entity.Order;

import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final OrderService service;

	public OrderController(OrderService service) {
		this.service = service;
	}

	@PostMapping
	public Order create(@RequestBody Order order) {
		return service.createOrder(order);
	}

	@PutMapping("/{id}")
	public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
	    return service.updateOrder(id, order);
	}
	@GetMapping
	public List<Order> list(@RequestParam(required = false) String status, @RequestParam(required = false) String name,
			@RequestParam(required = false) String phone) {
		return service.getOrders(status, name, phone);
	}

	@GetMapping("/dashboard")
	public Map<String, Object> dashboard() {
		return service.dashboard();
	}
}
