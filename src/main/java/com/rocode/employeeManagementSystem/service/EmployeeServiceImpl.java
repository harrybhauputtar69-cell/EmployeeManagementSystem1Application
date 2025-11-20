package com.rocode.employeeManagementSystem.service;

import com.rocode.employeeManagementSystem.dto.EmployeeReqDto;
import com.rocode.employeeManagementSystem.dto.EmployeeRespDto;
import com.rocode.employeeManagementSystem.entity.Employee;
import com.rocode.employeeManagementSystem.exception.EmployeeNotFound;
import com.rocode.employeeManagementSystem.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public EmployeeRespDto createEmp(EmployeeReqDto reqDto) {
        Employee employee = Employee.builder()
                .name(reqDto.getName())
                .email(reqDto.getEmail())
                .department(reqDto.getDepartment())
                .build();
        Employee savedEmp = repository.save(employee);
        return modelMapper.map(employee,EmployeeRespDto.class);
    }

    @Override
    public List<EmployeeRespDto> getAllEmp() {
        return repository.findAll().stream()
                .map(emp -> modelMapper.map(emp, EmployeeRespDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeRespDto getEmpById(Long id) {
        Employee employee = repository.findById(id).orElseThrow(()-> new EmployeeNotFound("Employee not found at " + id));
        return modelMapper.map(employee, EmployeeRespDto.class);
    }

    @Override
    public EmployeeRespDto updateEmpById(Long id, EmployeeReqDto reqDto) {
        Employee employee = repository.findById(id).orElseThrow(()->new EmployeeNotFound("Employee not found at " + id));
        Employee updatedEmp = Employee.builder()
                .id(employee.getId())
                .name(reqDto.getName())
                .email(reqDto.getEmail())
                .department(reqDto.getDepartment())
                .build();
        Employee save = repository.save(updatedEmp);
        return modelMapper.map(save,EmployeeRespDto.class);
    }

    @Override
    public void deleteEmp(Long id) {
        repository.findById(id).orElseThrow(()-> new EmployeeNotFound("Employee not found at " + id));
        repository.deleteById(id);
    }
}
