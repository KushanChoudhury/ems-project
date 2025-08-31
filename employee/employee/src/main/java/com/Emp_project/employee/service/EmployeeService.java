package com.Emp_project.employee.service;

import com.Emp_project.employee.entity.Employee;
import com.Emp_project.employee.repository.EmployeeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeeRepository employeeeRepository;

    public Employee postEmployee(Employee employee){
        return employeeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return employeeeRepository.findAll();
    }

    public void deleteEmployee(Long id){
        if(!employeeeRepository.existsById(id)){
            throw new EntityNotFoundException("Employee with ID "+id+" not found");
        }
        employeeeRepository.deleteById(id);
    }

    public Employee getEmployeeById(Long id){
        return employeeeRepository.findById(id).orElse(null);
    }

    public Employee updateEmployee(Long id, Employee employee){
        Optional<Employee> optionalEmployee =employeeeRepository.findById(id);
        if(optionalEmployee.isPresent()){
            Employee existingEmployee =optionalEmployee.get();

            existingEmployee.setEmail(employee.getEmail());
            existingEmployee.setName(employee.getName());
            existingEmployee.setPhone(employee.getPhone());
            existingEmployee.setDepartment(employee.getDepartment());

            return employeeeRepository.save(existingEmployee);
        }
        return null;
    }
}
