package com.EmployeeDep.empdep.Response;

import com.EmployeeDep.empdep.dto.DepartmentDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {
    private Integer empId;
    private String empName;
    private Integer empDepartment;
    private String empDesignation;
    private Double salary;
    private DepartmentDto dto;
}

