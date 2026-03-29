package com.vcube.OrderManagmentSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.OrderManagmentSystem.model.Customer;
import com.vcube.OrderManagmentSystem.model.Order;
import com.vcube.OrderManagmentSystem.repo.CustoerRepo;
import com.vcube.OrderManagmentSystem.service.OrderService;
import com.vcube.OrderManagmentSystem.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	
	@Autowired
	private OrderService orderservice;
	
	@Autowired
	private CustoerRepo customerrepo;
	
	
	
	@PostMapping("/{customerId}")
    public Order saveOrder(@PathVariable int customerId,
                            @RequestBody Order order) {

        Customer customer = customerrepo
                .findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        order.setCustomer(customer);

        return orderservice.saveOrder(order);
    }
	@GetMapping
	List<Order> gatAllOrders(){
		return orderservice.getAllOrders();
	}
	@GetMapping("/{id}")
	Order getOrderById(@PathVariable int id) {
		return orderservice.getOrderById(id);
	}
	@DeleteMapping("/{id}")
	void deleteOrder(@PathVariable int id) {
		orderservice.deleteOrder(id);
	}
	

}
