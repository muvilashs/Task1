package com.EmployeeDep.empdep.Service;

import com.EmployeeDep.empdep.dto.DepartmentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DepartmentClient {

    @Autowired
    private RestTemplate restTemplate;

    private final String BASE_URL = "http://localhost:9090/dept";

    public DepartmentDto getDepartment(Integer deptId) {
        return restTemplate.getForObject(BASE_URL + "/" + deptId, DepartmentDto .class);
    }
}

