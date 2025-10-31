package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dao.EmployeeDao;
import com.employee.entity.Employee;
import com.employee.globalexception.Agenotfound;
import com.employee.globalexception.Idnotfound;
import com.employee.globalexception.Namenotfound;
import com.employee.globalexception.Salarynotfound;

@Service
public class EmployeeService {
	@Autowired
	EmployeeDao ed;

	public String postall(List<Employee> a) {
		return ed.postall(a);
	}

	public List<Employee> getall() {
		return ed.getall();
	}

	public Employee get(Integer a) throws Idnotfound {
		if (ed.get(a) == null) {
			throw new Idnotfound("not found");
		} else {

			return ed.get(a);
		}
	}

	public List<Employee> getname(String a1) throws Namenotfound {
		if (ed.getname(a1) == null || ed.getname(a1).isEmpty()) {
			throw new Namenotfound("not found");
		} else {
			return ed.getname(a1);
		}
	}

	public List<Employee> getage(Integer a2) throws Agenotfound {
		if (ed.getage(a2) == null) {
			throw new Agenotfound("not found");
		} else {
			return ed.getage(a2);
		}
	}

	public List<Employee> getsalary(Integer a3) throws Salarynotfound {
		if (ed.getsalary(a3) == null || ed.getsalary(a3).isEmpty()) {
			throw new Salarynotfound("not found");
		} else {
			return ed.getsalary(a3);
		}
	}

}
