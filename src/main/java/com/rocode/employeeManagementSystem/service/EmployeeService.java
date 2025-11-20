package com.rocode.employeeManagementSystem.service;

import com.rocode.employeeManagementSystem.dto.EmployeeReqDto;
import com.rocode.employeeManagementSystem.dto.EmployeeRespDto;

import java.util.List;

public interface EmployeeService {
    EmployeeRespDto createEmp(EmployeeReqDto reqDto);
    List<EmployeeRespDto> getAllEmp();
    EmployeeRespDto getEmpById(Long id);
    EmployeeRespDto updateEmpById(Long id, EmployeeReqDto reqDto);
    void deleteEmp(Long id);
}
