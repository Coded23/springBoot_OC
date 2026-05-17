package com.employee.hremployee.repository;

import com.employee.hremployee.custom.CustomProperties;
import com.employee.hremployee.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class EmployeeProxy {

    @Autowired
    private CustomProperties cPros;

    //Get all employee
    //@return an iterable of all employees

    public Iterable<Employee> getEmployees() {
        String baseApiurl = cPros.getApiurl();  //get url of the API
        String getEmployeesUrl = baseApiurl + "/employees"; //complete the API with the endpoint to joint

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Iterable<Employee>> response = restTemplate.exchange(
                getEmployeesUrl, HttpMethod.GET,null,
                new ParameterizedTypeReference<Iterable<Employee>>() {});

        log.debug("Get employees call" + response.getStatusCode().toString());
        return response.getBody();
    }

    //Get an employee by id
    // return the id of the employee if matches the id in param

    public Employee getEmployee(int id) {
        String baseApiurl = cPros.getApiurl();
        String getEmployeeUrl = baseApiurl + "/employee/" + id;
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Employee> response = restTemplate.exchange(getEmployeeUrl, HttpMethod.GET,
                null,Employee.class);
        log.debug("Get employee call" + response.getStatusCode().toString());
        return response.getBody();
    }


    //Create a new employee
    //@param e the employee to create wihout id
    //@retrun - the employee full filled (with id)
    public Employee createEmployee(Employee e) {
        String baseApiUrl = cPros.getApiurl();
        String createEmployeeUrl = baseApiUrl + "/employee";

        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Employee> request = new HttpEntity<>(e);
        ResponseEntity<Employee> response = restTemplate.exchange(createEmployeeUrl,
                HttpMethod.POST, request, Employee.class);
        log.debug("Create employee call" + response.getStatusCode().toString());
        return response.getBody();
    }


//      Update an employee - using the PUT HTTP Method.
//      @param e Existing employee to update

    public Employee updateEmployee(Employee e) {
        String baseApiUrl = cPros.getApiurl();
        String updateEmployeeUrl = baseApiUrl + "/employee/"+e.getId();
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<Employee> request = new HttpEntity<>(e);
        ResponseEntity<Employee> response = restTemplate.exchange(updateEmployeeUrl, HttpMethod.PUT,
                request, Employee.class);

        log.debug("Update employee call" + response.getStatusCode().toString());

        return response.getBody();
    }
//
//   Delete an employee using exchange method of RestTemplate
//	 instead of delete method in order to log the response status code.
//   @param e The employee to delete
    public void deleteEmployee(int id) {
        String baseApiUrl = cPros.getApiurl();
        String deleteEmployeeUrl = baseApiUrl + "/employee/" + id;

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Void> response = restTemplate.exchange(deleteEmployeeUrl,
                HttpMethod.DELETE, null, void.class);

        log.debug("Delete employee call" + response.getStatusCode().toString());
    }

}
