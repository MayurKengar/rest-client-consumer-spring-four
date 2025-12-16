package com.rest.client.consumer.client;


import com.rest.client.consumer.model.EmployeeModel;
import com.rest.client.consumer.response.EmployeeResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.*;

@HttpExchange("http://localhost:9090/producer-app/employee")
public interface EmployeeClient {

    @GetExchange("/")
    EmployeeResponse getAllEmployee();

    @PostExchange("/add")
    EmployeeResponse addEmployee(@RequestBody EmployeeModel employeeModel);

    @PutExchange("/update")
    EmployeeResponse updateEmployee(@RequestBody EmployeeModel employeeModel);

    @DeleteExchange("/delete/{id}")
    EmployeeResponse deleteEmployee(@PathVariable(name = "id") Long id);
}
