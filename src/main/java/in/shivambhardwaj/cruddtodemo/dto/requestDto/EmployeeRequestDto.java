package in.shivambhardwaj.cruddtodemo.dto.requestDto;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeRequestDto {

    private String name;
    private String email;
    private int age;
    private String department;
    private double salary;
    private String designation;
    private String phoneNumber;
    private LocalDate joiningDate;
}