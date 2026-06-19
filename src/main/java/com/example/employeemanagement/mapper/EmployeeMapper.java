package com.example.employeemanagement.mapper;

import com.example.employeemanagement.dto.request.EmployeeRequestDto;
import com.example.employeemanagement.dto.response.EmployeeResponseDto;
import com.example.employeemanagement.entity.Employee;

public interface EmployeeMapper {

    Employee toEntity(EmployeeRequestDto requestDto);

    void updateEntity(Employee employee, EmployeeRequestDto requestDto);

    EmployeeResponseDto toResponseDto(Employee employee);
}
