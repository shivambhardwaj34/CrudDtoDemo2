package in.shivambhardwaj.cruddtodemo.service;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.EmployeeRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.EmployeeResponseDto;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    EmployeeResponseDto create(EmployeeRequestDto employeeRequestDto);

    List<EmployeeResponseDto> getAllEmployee();

    Optional<EmployeeResponseDto> getEmployeeById(Long id);

    EmployeeResponseDto updateEmployee(
            Long id,
            EmployeeRequestDto employeeRequestDto);

    void deleteEmployee(Long id);
}