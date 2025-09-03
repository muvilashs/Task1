package com.EmployeeDep.empdep.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {

    private String empName;

    private Integer empDepartment;

    private String empDesignation;

    private Double salary;
}
