package com.fullstack.repository;

import com.fullstack.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EmployeeRepository extends MongoRepository<Employee, Long> {

    //Custom Methods

    Employee findByEmpEmailIdAndEmpPassword(String empEmailId, String empPassword);

    List<Employee> findByEmpName(String empName);
}
