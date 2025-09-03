package com.EmployeeDep.empdep.Service;

import com.EmployeeDep.empdep.Repository.EmployeeRepository;
import com.EmployeeDep.empdep.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;


    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }


    public List<Employee> getAllEmployee() {
        return repository.findAll();
    }
}
