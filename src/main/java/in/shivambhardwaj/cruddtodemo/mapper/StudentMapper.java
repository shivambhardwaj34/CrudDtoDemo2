package in.shivambhardwaj.cruddtodemo.mapper;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.StudentResponseDto;
import in.shivambhardwaj.cruddtodemo.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    //Request DTO -> Entity me map karwane ke liye
    public static Student toEntity(StudentRequestDto studentRequestDto) {
        Student student = new Student();
        student.setName(studentRequestDto.getName());
        student.setEmail(studentRequestDto.getEmail());
        student.setAge(studentRequestDto.getAge());
        student.setRollNo(studentRequestDto.getRollNo());
        student.setSubject(studentRequestDto.getSubject());
        student.setPhoneNumber(studentRequestDto.getPhoneNumber());
        student.setAddress(studentRequestDto.getAddress());
        return student;
    }

    // Entity se -> Response DTO me
    public static StudentResponseDto toResponse(Student student) {

        StudentResponseDto dto = new StudentResponseDto();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        dto.setRollNo(student.getRollNo());
        dto.setSubject(student.getSubject());
        dto.setPhoneNumber(student.getPhoneNumber());
        dto.setAddress(student.getAddress());

        dto.setMessage("Student fetched successfully");

        return dto;
    }
}
