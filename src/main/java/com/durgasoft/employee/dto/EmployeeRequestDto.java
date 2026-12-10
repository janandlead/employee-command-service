package com.durgasoft.employee.dto;

import org.springframework.context.annotation.Scope;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Employee details accepted by command endpoints. Creation validates firstName
 * as non-blank and 3 to 10 characters long; update endpoints do not invoke
 * bean validation on this request.
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequestDto {
	
	
	@NotBlank(message = "Name is required")
	@Size(min = 3,max = 10, message = "Name must be 3-10 charecters")
	private String firstName;
	
	private String lastName;	
	private Double salary;
	private String dept;

	private String email;

}
