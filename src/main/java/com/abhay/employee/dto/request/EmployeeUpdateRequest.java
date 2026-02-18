package com.abhay.employee.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class EmployeeUpdateRequest {

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    private String department;

    @Positive
    private Double salary;
}