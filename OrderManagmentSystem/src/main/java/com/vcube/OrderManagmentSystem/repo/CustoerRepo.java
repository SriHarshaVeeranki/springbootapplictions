package com.vcube.OrderManagmentSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.OrderManagmentSystem.model.Customer;
@Repository
public interface CustoerRepo extends JpaRepository<Customer,Integer> {

}
