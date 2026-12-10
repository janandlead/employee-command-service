package com.durgasoft.employee.service;

import com.durgasoft.employee.dto.EmployeeRequestDto;
import com.durgasoft.employee.dto.EmployeeResponseDto;

/** Operations that modify employee records. */
public interface EmployeeService {

	/**
	 * Persists a new employee record from the supplied details.
	 *
	 * <p>The persistence layer generates an identifier for the new record.
	 * The response is populated from the saved entity and includes the ID,
	 * first name, last name, department, email, and salary.
	 *
	 * @param employeeRequestDto first name, last name, department, email, and salary to persist
	 * @return the saved employee, including its generated identifier
	 */
	public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto);
	
	/**
	 * Replaces the email of an existing employee.
	 *
	 * <p>The service looks up the employee by ID, assigns the supplied email
	 * value, and saves the entity. A {@code null} email clears the stored value.
	 *
	 * @param id employee identifier
	 * @param employeeRequestDto request containing the replacement email, which may be {@code null}
	 * @return a response populated with only the ID and email
	 * @throws org.springframework.web.server.ResponseStatusException if the employee is not found (404)
	 */
	public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);
	
	/**
	 * Removes an existing employee record from persistence.
	 *
	 * <p>The service loads the employee by ID and deletes the resulting entity.
	 *
	 * @param id employee identifier
	 * @throws org.springframework.web.server.ResponseStatusException if the employee is not found (404)
	 */
	public void deleteEmployee(Long id);
	
	/**
	 * Applies each non-null request field and persists the employee.
	 *
	 * <p>The service loads the employee by ID and applies any supplied first
	 * name, last name, department, email, or salary. It skips each
	 * {@code null} field and saves the entity even when all request fields
	 * are {@code null}.
	 *
	 * @param id employee identifier
	 * @param employeeRequestDto fields to update
	 * @return the full saved employee record, including fields omitted from the request
	 * @throws org.springframework.web.server.ResponseStatusException if the employee is not found (404)
	 */
	public EmployeeResponseDto patchEmployee(Long id, EmployeeRequestDto employeeRequestDto);
}
