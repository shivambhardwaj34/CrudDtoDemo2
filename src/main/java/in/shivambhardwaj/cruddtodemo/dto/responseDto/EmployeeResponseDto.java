package in.shivambhardwaj.cruddtodemo.dto.responseDto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeResponseDto {
    private String name;
    private String email;
    private int age;
    private String department;
    private String phoneNumber;
    private LocalDate joiningDate;
    public String message;

}
