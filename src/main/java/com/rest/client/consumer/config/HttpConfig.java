package com.rest.client.consumer.config;


import com.rest.client.consumer.client.EmployeeClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(basePackages = "com.rest.client.consumer.client",
        types = {EmployeeClient.class}, group = "employee-client")
public class HttpConfig {
}
