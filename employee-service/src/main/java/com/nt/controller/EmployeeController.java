package com.nt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Employee;

@RestController
public class EmployeeController {

	@GetMapping("/employee")
	public String getEmployee() {
		return new Employee(1,"Nikhil").toString();
	}
}
