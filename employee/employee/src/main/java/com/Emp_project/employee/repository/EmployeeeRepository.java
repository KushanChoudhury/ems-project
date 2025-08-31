package com.Emp_project.employee.repository;

import com.Emp_project.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeeRepository extends JpaRepository<Employee,Long> {
}
