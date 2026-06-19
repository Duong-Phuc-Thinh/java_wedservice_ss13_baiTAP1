package com.example.employeemanagement.mapper.impl;

import com.example.employeemanagement.dto.request.EmployeeRequestDto;
import com.example.employeemanagement.dto.response.EmployeeResponseDto;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.mapper.EmployeeMapper;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public Employee toEntity(EmployeeRequestDto requestDto) {
        return new Employee(
                null,
                requestDto.getFullName(),
                requestDto.getDepartment(),
                requestDto.getSalary()
        );
    }

    @Override
    public void updateEntity(Employee employee, EmployeeRequestDto requestDto) {
        employee.setFullName(requestDto.getFullName());
        employee.setDepartment(requestDto.getDepartment());
        employee.setSalary(requestDto.getSalary());
    }

    @Override
    public EmployeeResponseDto toResponseDto(Employee employee) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getFullName(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }
}
