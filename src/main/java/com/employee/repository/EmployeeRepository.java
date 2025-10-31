package com.employee.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>{
	@Query(value="select e from Employee e where e.name=:a1")
	List<Employee> getname(@Param("a1") String a1);
	
	@Query(value="select e from Employee e where e.age=:a2")
	List<Employee> getage(@Param ("a2")Integer a2);
	
	@Query(value="select e from Employee e where e.salary=:a3")
	List<Employee> getsalary(@Param ("a3")Integer a3);

	

	

}
