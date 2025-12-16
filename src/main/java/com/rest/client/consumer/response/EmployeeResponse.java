package com.rest.client.consumer.response;


import com.rest.client.consumer.model.EmployeeModel;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class EmployeeResponse {
    private EmployeeModel employeeModel;
    private Boolean status;
    private String message;
    private List<EmployeeModel> employees;
}
