
package com.ems.employee_management_system;

import java.util.List;
import org.springframework.stereotype.Service;

import com.ems.employee_management_system.dto.EmployeeRequestDTO;
import com.ems.employee_management_system.dto.EmployeeResponseDTO;

@Service
public class EmployeeService {

	private final EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	// Add employee
	public Employee saveEmployee(Employee employee) {

		if (employeeRepository.existsByEmail(employee.getEmail())) {
			throw new DuplicateEmailException("Email already exists!");
		}

		return employeeRepository.save(employee);
	}

	// Get all employees
	public List<EmployeeResponseDTO> getAllEmployees() {

	    List<Employee> employees = employeeRepository.findAll();

	    return employees.stream()
	            .map(this::convertToDTO)
	            .toList();
	}

	public EmployeeResponseDTO getEmployeeById(Integer id) {

	    Employee employee = employeeRepository.findById(id)
	        .orElseThrow(() ->
	            new EmployeeNotFoundException(
	                "Employee not found with ID: " + id
	            ));

	    return convertToDTO(employee);
	}

	// Delete employee
	public void deleteEmployee(Integer id) {
		employeeRepository.deleteById(id);
	}

	// Update employee
	public Employee updateEmployee(Integer id, Employee newEmployee) {

	    Employee existingEmployee = employeeRepository.findById(id)
	            .orElseThrow(() -> new EmployeeNotFoundException(
	                    "Employee not found with ID: " + id));

	    if (employeeRepository.existsByEmailAndIdNot(newEmployee.getEmail(), id)) {
	        throw new DuplicateEmailException("Email already exists!");
	    }

	    existingEmployee.setName(newEmployee.getName());
	    existingEmployee.setEmail(newEmployee.getEmail());
	    existingEmployee.setDepartment(newEmployee.getDepartment());
	    existingEmployee.setDesignation(newEmployee.getDesignation());
	    existingEmployee.setSalary(newEmployee.getSalary());

	    return employeeRepository.save(existingEmployee);
	}
	
	private Employee convertToEntity(EmployeeRequestDTO dto) {

	    Employee employee = new Employee();

	    employee.setName(dto.getName());
	    employee.setEmail(dto.getEmail());
	    employee.setDepartment(dto.getDepartment());
	    employee.setDesignation(dto.getDesignation());
	    employee.setSalary(dto.getSalary());

	    return employee;
	}
	
	private EmployeeResponseDTO convertToDTO(Employee employee) {

	    EmployeeResponseDTO dto = new EmployeeResponseDTO();

	    dto.setId(employee.getId());
	    dto.setName(employee.getName());
	    dto.setEmail(employee.getEmail());
	    dto.setDepartment(employee.getDepartment());
	    dto.setDesignation(employee.getDesignation());
	    dto.setSalary(employee.getSalary());

	    return dto;
	}
	
	public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto) {

	    Employee employee = convertToEntity(dto);

	    if (employeeRepository.existsByEmail(employee.getEmail())) {
	        throw new DuplicateEmailException("Email already exists!");
	    }

	    Employee savedEmployee = employeeRepository.save(employee);

	    return convertToDTO(savedEmployee);
	}
}
