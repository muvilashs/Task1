package com.EmployeeDep.empdep.Repository;

import com.EmployeeDep.empdep.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
