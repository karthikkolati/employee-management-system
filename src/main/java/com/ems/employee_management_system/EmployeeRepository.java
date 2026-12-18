package com.ems.employee_management_system;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	boolean existsByEmail(String email);
	boolean existsByEmailAndIdNot(String email, Integer id);
}
