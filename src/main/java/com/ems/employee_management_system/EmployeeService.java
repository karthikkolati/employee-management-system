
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
	public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto) {

		if (employeeRepository.existsByEmail(dto.getEmail())) {
			throw new DuplicateEmailException("Email already exists!");
		}

		Employee employee = convertToEntity(dto);

		Employee savedEmployee = employeeRepository.save(employee);

		return convertToDTO(savedEmployee);
	}

	// Get all employees
	public List<EmployeeResponseDTO> getAllEmployees() {

		List<Employee> employees = employeeRepository.findAll();

		return employees.stream().map(this::convertToDTO).toList();
	}

	// Get employee by ID
	public EmployeeResponseDTO getEmployeeById(Integer id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));

		return convertToDTO(employee);
	}

	// Update employee
	public EmployeeResponseDTO updateEmployee(Integer id, EmployeeRequestDTO dto) {

		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));

		if (employeeRepository.existsByEmailAndIdNot(dto.getEmail(), id)) {
			throw new DuplicateEmailException("Email already exists!");
		}

		existingEmployee.setName(dto.getName());
		existingEmployee.setEmail(dto.getEmail());
		existingEmployee.setDepartment(dto.getDepartment());
		existingEmployee.setDesignation(dto.getDesignation());
		existingEmployee.setSalary(dto.getSalary());

		Employee updatedEmployee = employeeRepository.save(existingEmployee);

		return convertToDTO(updatedEmployee);
	}

	// Delete employee
	public void deleteEmployee(Integer id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));

		employeeRepository.delete(employee);
	}

	// Convert DTO to Entity
	private Employee convertToEntity(EmployeeRequestDTO dto) {

		Employee employee = new Employee();

		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setDepartment(dto.getDepartment());
		employee.setDesignation(dto.getDesignation());
		employee.setSalary(dto.getSalary());

		return employee;
	}

	// Convert Entity to DTO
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
}
