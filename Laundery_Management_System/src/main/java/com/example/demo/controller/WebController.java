package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

@Controller
public class WebController {

	private final OrderService service;

	public WebController(OrderService service) {
		this.service = service;
	}

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("order", new Order());
		return "index";
	}

	@PostMapping("/create")
	public String createOrder(@ModelAttribute Order order, Model model) {
		Order created = service.createOrder(order);
		model.addAttribute("message", "Order Created: " + created.getOrderId());
		model.addAttribute("order", new Order());
		return "index";
	}

	@GetMapping("/orders-view")
	public String viewOrders(Model model) {
		model.addAttribute("orders", service.getOrders(null, null, null));
		return "orders";
	}

	@GetMapping("/dashboard-view")
	public String dashboard(Model model) {
		model.addAttribute("data", service.dashboard());
		return "dashboard";
	}
}
