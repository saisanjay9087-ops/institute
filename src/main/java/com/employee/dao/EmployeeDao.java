package com.employee.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepository ed;

	public String postall(List<Employee> a) {
		ed.saveAll(a);
		return "save";

	}

	public List<Employee> getall() {
		return ed.findAll();
	}

	public Employee get(Integer a) {
		return ed.findById(a).orElse(null);
	}

	public List<Employee> getname(String a1) {
		return ed.getname(a1);
	}

	public List<Employee> getage(Integer a2) {
		return ed.getage(a2);
	}

	public List<Employee> getsalary(Integer a3) {
		return ed.getsalary(a3);
	}

}
