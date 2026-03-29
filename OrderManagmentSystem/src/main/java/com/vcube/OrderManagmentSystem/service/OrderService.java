package com.vcube.OrderManagmentSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.OrderManagmentSystem.model.Order;
import com.vcube.OrderManagmentSystem.repo.OrderRepo;
@Service
public class OrderService {
	@Autowired
	OrderRepo orderrepo;
	
	public Order saveOrder(Order order) {
		return orderrepo.save(order);
	}
	
	public List<Order> getAllOrders(){
		return orderrepo.findAll();
	}
	public Order getOrderById(int id) {
		return orderrepo.findById(id).orElseThrow();
	}
	public void deleteOrder(int id) {
		orderrepo.deleteById(id);
	}

}
