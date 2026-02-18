package com.abhay.employee.service;

import com.abhay.employee.dto.request.EmployeeCreateRequest;
import com.abhay.employee.dto.request.EmployeeUpdateRequest;
import com.abhay.employee.dto.response.EmployeeResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


public interface EmployeeService {

    EmployeeResponse create(EmployeeCreateRequest request);
    EmployeeResponse update(Long id, EmployeeUpdateRequest request);

    EmployeeResponse getById(Long id);

    Page<EmployeeResponse> getAll(int page, int size);

    void delete(Long id);
}
