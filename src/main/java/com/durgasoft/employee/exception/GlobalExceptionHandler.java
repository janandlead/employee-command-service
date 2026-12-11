package com.durgasoft.employee.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ErrorResponse handleEmployeeNotFoundException(EmployeeNotFoundException employeeNotFoundException,
			HttpServletRequest httpServletRequest) {

		return ErrorResponse.builder().timestamp(LocalDateTime.now()).status(HttpStatus.NOT_FOUND.value())
				.error(HttpStatus.NOT_FOUND.getReasonPhrase()).message(employeeNotFoundException.getMessage())
				.path(httpServletRequest.getRequestURI()).build();

	}
	
	
	@ExceptionHandler(DuplicateEmployeeException.class)
	public ErrorResponse handleDuplicateEmployeeException(DuplicateEmployeeException duplicateEmployeeException,
			HttpServletRequest httpServletRequest) {

		return ErrorResponse.builder().timestamp(LocalDateTime.now()).status(HttpStatus.CONFLICT.value())
				.error(HttpStatus.CONFLICT.getReasonPhrase()).message(duplicateEmployeeException.getMessage())
				.path(httpServletRequest.getRequestURI()).build();

	}


}
