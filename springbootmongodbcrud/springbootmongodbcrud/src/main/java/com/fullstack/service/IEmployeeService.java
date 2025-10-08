package com.fullstack.service;

import com.fullstack.model.Employee;

import java.util.List;
import java.util.Optional;

public interface IEmployeeService {

    Employee signup(Employee employee);

    boolean signIn(String empEmailId, String empPassword);

    Optional<Employee> findById(long empId);

    List<Employee> findAll();

    List<Employee> findByName(String empName);

    Employee update(long empId, Employee employee);

    void deleteById(long empId);
}
