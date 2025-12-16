package com.rest.client.consumer.api;


import com.rest.client.consumer.client.EmployeeClient;
import com.rest.client.consumer.model.EmployeeModel;
import com.rest.client.consumer.response.EmployeeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee/client")
@RequiredArgsConstructor
public class EmployeeConsumerController {
    private final EmployeeClient employeeClient;

    @GetMapping("/")
    public ResponseEntity<EmployeeResponse> getAllEmployee() {
        return ResponseEntity.ok(employeeClient.getAllEmployee());
    }

    @PostMapping("/add")
    public ResponseEntity<EmployeeResponse> addEmployee(@RequestBody
                                                        EmployeeModel employeeModel) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(employeeClient.addEmployee(employeeModel));
    }

    @PutMapping("/update")
    public ResponseEntity<EmployeeResponse> updateEmployee(@RequestBody
                                                           EmployeeModel employeeModel) {
        return ResponseEntity.ok(employeeClient.updateEmployee(employeeModel));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<EmployeeResponse> deleteEmployee(@PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(employeeClient.deleteEmployee(id));
    }
}
