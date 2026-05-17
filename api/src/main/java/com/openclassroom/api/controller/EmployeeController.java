package com.openclassroom.api.controller;

import com.openclassroom.api.model.Employee;
import com.openclassroom.api.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
//@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

//  Create - Add a new employee
    @PostMapping("/employee")
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeService.saveEmployee(employee);
    }

    //Read - Get all employees
    //@return - an iterable object of employee full filled
    @GetMapping("/employees")
    public Iterable<Employee> findAll() {
        return employeeService.getEmployees();
    }

    //Read - Get one employee
    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable("id") final Long id){
        Optional<Employee> employee = employeeService.getEmployee(id);
        if(employee.isPresent()){
            return employee.get();
        } else{
            return null;
        }
    }

    //Update - Update an existing employee
    //@param id - id of the employee to update
    //@param employee - the employee object to update

    @PutMapping("/employee/{id}")
    public Employee updateEmployee(@RequestBody Employee employee, @PathVariable("id") final Long id){
        Optional<Employee> e = employeeService.getEmployee(id);
        if(e.isPresent()){
            Employee currentEmployee = e.get();
            String firstName = employee.getFirstName();
            if(firstName != null){
                currentEmployee.setFirstName(firstName);
            }
            String lastName = employee.getLastName();
            if(employee.getLastName() != null){
                currentEmployee.setLastName(lastName);
            }
            String email = employee.getEmail();
            if(employee.getEmail() != null){
                currentEmployee.setEmail(email);
            }

            String password = employee.getPassword();
            if(password != null){
                currentEmployee.setPassword(password);
            }
            employeeService.saveEmployee(currentEmployee);
        } else{
            return null;
        }
        return employee;
    }

    //Delete - Delete an employee
    //@param id - id of the employee to delete
    @DeleteMapping("/employee/{id}")
    public void deleteEmployee(@PathVariable("id") final Long id){
        employeeService.deleteEmployee(id);
    }
}
