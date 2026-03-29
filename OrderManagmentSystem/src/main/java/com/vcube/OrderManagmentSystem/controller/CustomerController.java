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
import com.vcube.OrderManagmentSystem.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
	
	
	@Autowired
	private CustomerService customerService;
	
	
	@PostMapping
	Customer saveCustomer(@RequestBody Customer customer) {
		return customerService.saveCustomer(customer);
	}
	@GetMapping
	List<Customer> gstAllCustomers(){
		return customerService.getAllCustomers();
		
	}
	
	
	@GetMapping("/{id}")
	Customer getCustomerById(@PathVariable int id) {
		return customerService.getCustomerById(id);
	}
	
	@DeleteMapping("/{id}")
	void deleteCustomer(@PathVariable int id) {
		customerService.deleteCustomer(id);
	}

}
