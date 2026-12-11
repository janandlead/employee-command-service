package com.durgasoft.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.durgasoft.employee.entity.Employee;
/** Spring Data repository for employee persistence by numeric identifier. */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	boolean existsByEmail(String email);
	

}
