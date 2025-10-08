package com.fullstack.controller;


import com.fullstack.model.Employee;
import com.fullstack.service.IEmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
@Slf4j
@RequiredArgsConstructor
public class EmployeeController {

    private final IEmployeeService employeeService;

    @PostMapping("/signup")
    public ResponseEntity<Employee> signup(@RequestBody Employee employee){
        return new ResponseEntity<>(employeeService.signup(employee), HttpStatus.CREATED);
    }

    @GetMapping("/signin/{empEmailId}/{empPassword}")
    public ResponseEntity<Boolean> signIn(@PathVariable String empEmailId, @PathVariable String empPassword){
        return new ResponseEntity<>(employeeService.signIn(empEmailId,empPassword), HttpStatus.OK);
    }

    @GetMapping("/findbyid{empId}")
    public ResponseEntity<Optional<Employee>> findById(@PathVariable long empId){
        return new ResponseEntity<>(employeeService.findById(empId), HttpStatus.OK);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Employee>> findAll(){
        return new ResponseEntity<>(employeeService.findAll(), HttpStatus.OK);
    }

    @GetMapping("findbyname/{empName}")
    public ResponseEntity<List<Employee>> findByName(@PathVariable String empName){
        return new ResponseEntity<>(employeeService.findByName(empName), HttpStatus.OK);
    }

    @PutMapping("update{empId}")
    public ResponseEntity<Employee> update(@PathVariable long empId, @RequestBody Employee employee){
        return new ResponseEntity<>(employeeService.update(empId, employee), HttpStatus.CREATED);
    }

    @DeleteMapping("/deletebyid{empId}")
    public ResponseEntity<String> deleteById(@PathVariable long empId){
        employeeService.deleteById(empId);
        return new ResponseEntity<>("Data Deleted Sucessfully", HttpStatus.OK);
    }
}
