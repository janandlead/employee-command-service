package com.durgasoft.employee.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.durgasoft.employee.dto.EmployeeRequestDto;
import com.durgasoft.employee.dto.EmployeeResponseDto;
import com.durgasoft.employee.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/** HTTP endpoints for employee creation, updates, and deletion. */
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeService employeeService;

	// POST
	/**
	 * Creates an employee. Spring MVC returns HTTP 400 if request validation fails.
	 *
	 * <p>Handles {@code POST /api/v1/employees}. Bean Validation requires a
	 * non-blank first name of 3 to 10 characters. The persistence mapping also
	 * requires a last name. On success, the endpoint returns HTTP 200 with the
	 * saved employee as JSON.
	 *
	 * @param employeeRequestDto employee details from the JSON request body
	 * @return the saved employee, including the generated ID
	 */
	@PostMapping
	public EmployeeResponseDto createEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto) {

		return employeeService.createEmployee(employeeRequestDto);

	}

	/**
	 * Replaces the employee's email with the value in the request body.
	 *
	 * <p>Handles {@code PUT /api/v1/employees/{id}}. The service reads only the
	 * email field. An omitted email binds to {@code null}, which clears the
	 * stored email. On success, the endpoint returns HTTP 200.
	 *
	 * @param id employee identifier from the URL path
	 * @param employeeRequestDto request containing the replacement email, which may be {@code null}
	 * @return a response with the ID and email populated
	 * @throws org.springframework.web.server.ResponseStatusException if the employee is not found (404)
	 */
	@PutMapping("/{id}")
	public EmployeeResponseDto updateEmployee(@PathVariable Long id,
			@RequestBody EmployeeRequestDto employeeRequestDto) {

		return employeeService.updateEmployee(id, employeeRequestDto);
	}

	/**
	 * Deletes an employee and returns HTTP 200 with an empty body on success.
	 *
	 * <p>Handles {@code DELETE /api/v1/employees/{id}}. The service looks up the
	 * employee before deleting it, so a repeat request for the same ID returns
	 * HTTP 404 after the first deletion succeeds.
	 *
	 * @param id employee identifier from the URL path
	 * @throws org.springframework.web.server.ResponseStatusException if the employee is not found (404)
	 */
	@DeleteMapping("/{id}")
	public void deleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployee(id);
	}

	/**
	 * Applies the non-null values from the JSON request body.
	 *
	 * <p>Handles {@code PATCH /api/v1/employees/{id}}. The request can supply a
	 * first name, last name, department, email, or salary. Both omitted fields
	 * and explicit JSON null values are skipped. On success, the endpoint
	 * returns HTTP 200 with the saved employee as JSON.
	 *
	 * @param id employee identifier from the URL path
	 * @param employeeRequestDto employee details to apply
	 * @return the full saved employee record
	 * @throws org.springframework.web.server.ResponseStatusException if the employee is not found (404)
	 */
	@PatchMapping("/{id}")
	public EmployeeResponseDto patchEmployee(@PathVariable Long id,
			@RequestBody EmployeeRequestDto employeeRequestDto) {
		return employeeService.patchEmployee(id, employeeRequestDto);
	}

}
