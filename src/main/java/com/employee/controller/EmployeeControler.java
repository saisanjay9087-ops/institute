package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.entity.Employee;
import com.employee.globalexception.Agenotfound;
import com.employee.globalexception.Idnotfound;
import com.employee.globalexception.Namenotfound;
import com.employee.globalexception.Salarynotfound;
import com.employee.service.EmployeeService;

@RestController

public class EmployeeControler {
	@Autowired
	EmployeeService s;

	@PostMapping(value = "/postvalue")
	public String postall(@RequestBody List<Employee> a) {
		return s.postall(a);
	}

	@GetMapping(value = "/getvalue")
	public List<Employee> getall() {
		return s.getall();
	}

	@GetMapping(value = "/getvalue/{a}")
	public Employee get(@PathVariable Integer a) throws Idnotfound {
		return s.get(a);
	}

	@GetMapping(value = "/getname/{a1}")
	public List<Employee> getname(@PathVariable String a1) throws Namenotfound {
		return s.getname(a1);
	}

	@GetMapping(value = "/getage/{a2}")
	public List<Employee> getage(@PathVariable Integer a2) throws Agenotfound {
		return s.getage(a2);
	}

	@GetMapping(value = "/getsalary/{a3}")
	public List<Employee> getsalary(@PathVariable Integer a3) throws Salarynotfound {
		return s.getsalary(a3);
	}
}