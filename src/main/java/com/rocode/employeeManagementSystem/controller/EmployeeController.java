package com.rocode.employeeManagementSystem.controller;

import com.rocode.employeeManagementSystem.dto.EmployeeReqDto;
import com.rocode.employeeManagementSystem.dto.EmployeeRespDto;
import com.rocode.employeeManagementSystem.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService service;

    @PostMapping
    public ResponseEntity<EmployeeRespDto> createEmp(@Valid @RequestBody EmployeeReqDto reqDto){
        return ResponseEntity.ok(service.createEmp(reqDto));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeRespDto>> getAllEmp(){
        return ResponseEntity.ok(service.getAllEmp());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeRespDto> getEmpById(@PathVariable Long id){
        return ResponseEntity.ok(service.getEmpById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeRespDto> updateEmpById(@Valid @PathVariable Long id, @RequestBody EmployeeReqDto reqDto){
        return ResponseEntity.ok(service.updateEmpById(id,reqDto));
    }

    @DeleteMapping("/{id}")
    public String deleteEmp(@PathVariable Long id){
        service.deleteEmp(id);
        return "Employee deleted successfully";
    }
}
