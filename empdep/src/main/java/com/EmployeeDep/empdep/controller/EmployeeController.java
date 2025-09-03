package com.EmployeeDep.empdep.controller;

import com.EmployeeDep.empdep.Repository.EmployeeRepository;
import com.EmployeeDep.empdep.Response.EmployeeResponse;
import com.EmployeeDep.empdep.Service.DepartmentClient;
import com.EmployeeDep.empdep.Service.EmployeeService;
import com.EmployeeDep.empdep.dto.DepartmentDto;
import com.EmployeeDep.empdep.dto.EmployeeRequest;
import com.EmployeeDep.empdep.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/empl")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @Autowired
    private DepartmentClient departmentClient;

    @Autowired
    private EmployeeRepository repository;

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        return ResponseEntity.ok(service.saveEmployee(employee));
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee() {
        return ResponseEntity.ok(service.getAllEmployee());
    }


    @GetMapping("/{id}")
    public EmployeeResponse getEmployee(@PathVariable Integer id) {
        Employee emp = repository.findById(id).orElse(null);
        if (emp == null) return null;

        // Here empDepartment should store the deptId from Employee table
        DepartmentDto dept = departmentClient.getDepartment(Integer.parseInt(String.valueOf(emp.getEmpDepartment())));

        return new EmployeeResponse(
                emp.getEmpId(),
                emp.getEmpName(),
                emp.getEmpDepartment(),
                emp.getEmpDesignation(),
                emp.getSalary(),
                dept
        );
    }
}
