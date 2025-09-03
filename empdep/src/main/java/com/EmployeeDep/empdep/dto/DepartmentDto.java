package com.EmployeeDep.empdep.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {
    private Integer deptId;
    private String deptName;
    private String description;
    private Integer status;
}

