package com.employee.hremployee.service;

import com.employee.hremployee.model.Employee;
import com.employee.hremployee.repository.EmployeeProxy;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Data
@Service
public class EmployeeService {

    @Autowired
    private EmployeeProxy employeeProxy;

    public Employee getEmployee(final int id){
        return employeeProxy.getEmployee(id);
    }

    public Iterable<Employee> getEmployees() {
        return employeeProxy.getEmployees();
    }

   public void deleteEmployee(final int id) {
        employeeProxy.deleteEmployee(id);
    }

    public Employee saveEmployee(Employee employee) {
        Employee savedEmployee;

        //Rule: the Firstname must be Capital letters

        employee.setLastName(employee.getLastName().toUpperCase());

        if(employee.getId() == null) {
            //Null id means it is a new employee
            savedEmployee = employeeProxy.createEmployee(employee);
        }else{
            savedEmployee = employeeProxy.updateEmployee(employee);
        }

        return savedEmployee;
    }
}

