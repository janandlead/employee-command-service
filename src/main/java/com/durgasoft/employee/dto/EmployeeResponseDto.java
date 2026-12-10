package com.durgasoft.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Employee data returned by command endpoints. The email update operation
 * populates only id and email; other fields remain null.
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeResponseDto {
	
	private Long id;
	private String firstName;
	private String lastName;	
	private Double salary;
	private String dept;
	private String email;

}
