package com.vcube.OrderManagmentSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.OrderManagmentSystem.model.Customer;
import com.vcube.OrderManagmentSystem.repo.CustoerRepo;

@Service
public class CustomerService {
	
	@Autowired
	CustoerRepo customerrepo;
	
	public Customer saveCustomer(Customer customer) {
	return customerrepo.save(customer);
	}
	
	public List<Customer> getAllCustomers(){
		return customerrepo.findAll();
		
	}
	public Customer getCustomerById(int id) {
		return customerrepo.findById(id).orElseThrow();
	}
	public void deleteCustomer(int id) {
		customerrepo.deleteById(id);
		
	}

}