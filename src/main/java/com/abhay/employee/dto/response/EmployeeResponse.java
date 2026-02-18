package com.abhay.employee.dto.response;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class EmployeeResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
    private Double salary;
}