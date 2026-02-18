package com.abhay.employee.service.impl;


import com.abhay.employee.dto.request.EmployeeCreateRequest;
import com.abhay.employee.dto.request.EmployeeUpdateRequest;
import com.abhay.employee.dto.response.EmployeeResponse;
import com.abhay.employee.entity.Employee;
import com.abhay.employee.exception.ResourceNotFoundException;
import com.abhay.employee.repository.EmployeeRepository;
import com.abhay.employee.service.EmployeeService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;


@Service

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public EmployeeResponse create(EmployeeCreateRequest request) {
        Employee employee = Employee.builder()
                .name(request.getName())
                .email(request.getEmail())
                .department(request.getDepartment())
                .salary(request.getSalary())
                .build();

        Employee saved = repository.save(employee);
        return mapToResponse(saved);
    }

    @Override
    public EmployeeResponse update(Long id, EmployeeUpdateRequest request) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());

        Employee updated = repository.save(employee);

        return mapToResponse(updated);
    }


    @Override
    public EmployeeResponse getById(Long id) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        return mapToResponse(employee);
    }

    @Override
    public Page<EmployeeResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found");
        }
        repository.deleteById(id);
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .name(employee.getName())
                .email(employee.getEmail())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .build();
    }
}

