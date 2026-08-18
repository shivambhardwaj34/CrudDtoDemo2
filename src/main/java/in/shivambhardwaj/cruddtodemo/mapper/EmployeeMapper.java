package in.shivambhardwaj.cruddtodemo.mapper;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.EmployeeRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.EmployeeResponseDto;
import in.shivambhardwaj.cruddtodemo.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    //mapDto to -> entity
    public static Employee mapToEntity(EmployeeRequestDto employeeRequestDto){
        Employee dto = new Employee();
        dto.setName(employeeRequestDto.getName());
        dto.setEmail(employeeRequestDto.getEmail());
        dto.setAge(employeeRequestDto.getAge());
        dto.setSalary(employeeRequestDto.getSalary());
        dto.setDepartment(employeeRequestDto.getDepartment());
        dto.setDesignation(employeeRequestDto.getDesignation());
        dto.setPhoneNumber(employeeRequestDto.getPhoneNumber());
        dto.setJoiningDate(employeeRequestDto.getJoiningDate());
        return dto;
    }

    // map Entity to ->> dto
    public static EmployeeResponseDto entityToDto(Employee employee){
        EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
        employeeResponseDto.setName(employee.getName());
        employeeResponseDto.setEmail(employee.getEmail());
       employeeResponseDto.setAge(employee.getAge());
       employeeResponseDto.setDepartment(employee.getDepartment());
       employeeResponseDto.setPhoneNumber(employee.getPhoneNumber());
       employeeResponseDto.setJoiningDate(employee.getJoiningDate());
       employeeResponseDto.setMessage("Student saved successfully !❤️");
       return employeeResponseDto;
    }
}
