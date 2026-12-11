package com.durgasoft.employee.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.durgasoft.employee.dto.EmployeeRequestDto;
import com.durgasoft.employee.dto.EmployeeResponseDto;
import com.durgasoft.employee.repository.EmployeeRepository;
import com.durgasoft.employee.entity.Employee;
import com.durgasoft.employee.exception.DuplicateEmployeeException;
import com.durgasoft.employee.exception.EmployeeNotFoundException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/** Repository-backed implementation of employee command operations. */
@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Copies the request fields into a new entity and builds the response from the
	 * entity returned by the repository's save operation.
	 */
	@Override
	public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto) {
	
		log.info("Started EmployeeServiceImpl -> createEmployee");
		
		boolean emailExist= employeeRepository.existsByEmail(employeeRequestDto.getEmail());
		if(emailExist) {
			throw new DuplicateEmployeeException("Employee already exists with email: "+employeeRequestDto.getEmail());
		
		}

		// 1. Build the Employee entity from the request DTO

		Employee employee = new Employee();

		employee.setFirstName(employeeRequestDto.getFirstName());
		employee.setLastName(employeeRequestDto.getLastName());
		employee.setDept(employeeRequestDto.getDept());
		employee.setEmail(employeeRequestDto.getEmail());
		employee.setSalary(employeeRequestDto.getSalary());

		// 2. Save the employee record into the database
		Employee emp = employeeRepository.save(employee);

		// 3. Build and return the response DTO
		EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();

		employeeResponseDto.setFirstName(emp.getFirstName());
		employeeResponseDto.setLastName(emp.getLastName());
		employeeResponseDto.setSalary(emp.getSalary());
		employeeResponseDto.setEmail(emp.getEmail());
		employeeResponseDto.setDept(emp.getDept());
		employeeResponseDto.setId(emp.getId());
		
		log.info("Ending of EmployeeServiceImpl -> createEmployee");

		return employeeResponseDto;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Loads the entity by ID, sets its email, and builds the response from the
	 * saved entity's ID and email.
	 */
	@Override
	public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) {
		// Will check employee avialability
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found with id:" + id));

		employee.setEmail(employeeRequestDto.getEmail());

		Employee updatedEmp = employeeRepository.save(employee);

		return EmployeeResponseDto.builder().id(updatedEmp.getId()).email(updatedEmp.getEmail()).build();

	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Passes the loaded entity to the repository's delete operation.
	 */
	@Override
	public void deleteEmployee(Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() ->  new EmployeeNotFoundException("Employee Not Found with id:" + id));

		employeeRepository.delete(employee);
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Checks each patchable field individually, saves the modified entity, and maps
	 * all employee fields from the saved entity.
	 */
	@Override
	public EmployeeResponseDto patchEmployee(Long id, EmployeeRequestDto employeeRequestDto) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));

		if (employeeRequestDto.getFirstName() != null) {
			employee.setFirstName(employeeRequestDto.getFirstName());
		}

		if (employeeRequestDto.getLastName() != null) {
			employee.setLastName(employeeRequestDto.getLastName());
		}

		if (employeeRequestDto.getEmail() != null) {
			employee.setEmail(employeeRequestDto.getEmail());
		}

		if (employeeRequestDto.getSalary() != null) {
			employee.setSalary(employeeRequestDto.getSalary());
		}

		if (employeeRequestDto.getDept() != null) {
			employee.setDept(employeeRequestDto.getDept());
		}

		Employee updatedEmployee = employeeRepository.save(employee);

		return EmployeeResponseDto.builder().firstName(updatedEmployee.getFirstName())
				.lastName(updatedEmployee.getLastName()).dept(updatedEmployee.getDept())
				.email(updatedEmployee.getEmail()).salary(updatedEmployee.getSalary()).id(updatedEmployee.getId())
				.build();
	}

}
