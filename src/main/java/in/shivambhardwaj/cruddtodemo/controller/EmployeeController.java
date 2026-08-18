package in.shivambhardwaj.cruddtodemo.controller;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.EmployeeRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.EmployeeResponseDto;
import in.shivambhardwaj.cruddtodemo.service.EmployeeService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;


    // CREATE
    @PostMapping
    public ResponseEntity<EmployeeResponseDto> create(
            @RequestBody EmployeeRequestDto employeeRequestDto) {

        EmployeeResponseDto createdEmployee =
                employeeService.create(employeeRequestDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdEmployee);
    }


    // GET ALL
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployee() {

        List<EmployeeResponseDto> allEmployee =
                employeeService.getAllEmployee();

        return ResponseEntity.ok(allEmployee);
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(
            @PathVariable Long id) {

        Optional<EmployeeResponseDto> employee =
                employeeService.getEmployeeById(id);

        return employee
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeRequestDto employeeRequestDto) {

        EmployeeResponseDto updatedEmployee =
                employeeService.updateEmployee(
                        id,
                        employeeRequestDto
                );

        return ResponseEntity.ok(updatedEmployee);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }
}