package in.shivambhardwaj.cruddtodemo.service.impl;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.EmployeeRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.EmployeeResponseDto;
import in.shivambhardwaj.cruddtodemo.entity.Employee;
import in.shivambhardwaj.cruddtodemo.mapper.EmployeeMapper;
import in.shivambhardwaj.cruddtodemo.repository.EmployeeRepository;
import in.shivambhardwaj.cruddtodemo.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    // CREATE
    @Override
    public EmployeeResponseDto create(
            EmployeeRequestDto employeeRequestDto) {

        Employee employee =
                EmployeeMapper.mapToEntity(employeeRequestDto);

        Employee savedEmployee =
                employeeRepository.save(employee);

        return EmployeeMapper.entityToDto(savedEmployee);
    }


    // GET ALL
    @Override
    public List<EmployeeResponseDto> getAllEmployee() {

        List<Employee> employees =
                employeeRepository.findAll();

        return employees.stream()
                .map(EmployeeMapper::entityToDto)
                .toList();
    }


    // GET BY ID
    @Override
    public Optional<EmployeeResponseDto> getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .map(EmployeeMapper::entityToDto);
    }


    // UPDATE
    @Override
    public EmployeeResponseDto updateEmployee(
            Long id,
            EmployeeRequestDto employeeRequestDto) {

        Employee existingEmployee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found with id: " + id
                                ));

        existingEmployee.setName(employeeRequestDto.getName());
        existingEmployee.setEmail(employeeRequestDto.getEmail());
        existingEmployee.setAge(employeeRequestDto.getAge());
        existingEmployee.setDepartment(employeeRequestDto.getDepartment());
        existingEmployee.setSalary(employeeRequestDto.getSalary());
        existingEmployee.setDesignation(employeeRequestDto.getDesignation());
        existingEmployee.setPhoneNumber(employeeRequestDto.getPhoneNumber());
        existingEmployee.setJoiningDate(employeeRequestDto.getJoiningDate());

        Employee updatedEmployee =
                employeeRepository.save(existingEmployee);

        return EmployeeMapper.entityToDto(updatedEmployee);
    }


    // DELETE
    @Override
    public void deleteEmployee(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found with id: " + id
                                ));

        employeeRepository.delete(employee);
    }
}