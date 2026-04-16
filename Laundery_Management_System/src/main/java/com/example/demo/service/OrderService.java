package com.example.demo.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Item;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderStatus;
import com.example.demo.exception.AppException;
import com.example.demo.repository.OrderRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
	
	private final OrderRepository repository;

	public OrderService(OrderRepository repository) {
	    this.repository = repository;
	}

	private Map<String, Order> orders = new HashMap<>();

	private Map<String, Double> priceMap = Map.of("Shirt", 10.0, "Pants", 15.0, "Saree", 20.0);

	public Order createOrder(Order order) {

	    if (order.getItems() == null || order.getItems().isEmpty()) {
	        throw new AppException("Items cannot be empty", HttpStatus.BAD_REQUEST);
	    }

	    
	    order.setStatus(OrderStatus.RECEIVED);

	    double total = 0;
	    for (Item item : order.getItems()) {
	        double price = priceMap.getOrDefault(item.getType(), 0.0);
	        total += price * item.getQuantity();
	    }

	    order.setTotalAmount(total);

	    return repository.save(order);
	}
	public Order updateOrder(Long id, Order updatedOrder) {

	    Order existing = repository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Order not found"));

	    existing.setCustomerName(updatedOrder.getCustomerName());
	    existing.setPhone(updatedOrder.getPhone());
	    existing.setStatus(updatedOrder.getStatus());

	   
	    if (existing.getItems() != null) {
	        existing.getItems().clear();
	    }

	    if (updatedOrder.getItems() != null) {
	        for (Item item : updatedOrder.getItems()) {
	            existing.getItems().add(item);
	        }
	    }

	    double total = 0;
	    for (Item item : existing.getItems()) {
	        if (item.getType().equalsIgnoreCase("Shirt")) {
	            total += item.getQuantity() * 10;
	        } else if (item.getType().equalsIgnoreCase("Pants")) {
	            total += item.getQuantity() * 15;
	        }
	    }

	    existing.setTotalAmount(total);

	    return repository.save(existing);
	}
	public List<Order> getOrders(String status, String name, String phone) {

	    List<Order> orders;

	    if (status != null) {
	        orders = repository.findAll().stream()
	                .filter(o -> o.getStatus().name().equalsIgnoreCase(status))
	                .toList();
	    } else if (name != null) {
	        orders = repository.findByCustomerNameIgnoreCase(name);
	    } else if (phone != null) {
	        orders = repository.findByPhone(phone);
	    } else {
	        orders = repository.findAll();
	    }

	    if (orders.isEmpty()) {
	        throw new AppException("No orders found", HttpStatus.NOT_FOUND);
	    }

	    return orders;
	}

	public Map<String, Object> dashboard() {

		if (orders.isEmpty()) {
			throw new AppException("No data available", HttpStatus.NOT_FOUND);
		}

		Map<String, Object> data = new HashMap<>();

		data.put("totalOrders", orders.size());

		double revenue = orders.values().stream().mapToDouble(Order::getTotalAmount).sum();

		data.put("totalRevenue", revenue);

		Map<String, Long> statusCount = orders.values().stream()
				.collect(Collectors.groupingBy(o -> o.getStatus().name(), Collectors.counting()));

		data.put("statusCount", statusCount);

		return data;
	}
}
