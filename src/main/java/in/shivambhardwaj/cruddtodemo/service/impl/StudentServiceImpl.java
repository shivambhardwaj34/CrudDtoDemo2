package in.shivambhardwaj.cruddtodemo.service.impl;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.StudentResponseDto;
import in.shivambhardwaj.cruddtodemo.entity.Student;
import in.shivambhardwaj.cruddtodemo.mapper.StudentMapper;
import in.shivambhardwaj.cruddtodemo.repository.StudentRepository;
import in.shivambhardwaj.cruddtodemo.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    // CREATE
    @Override
    public StudentResponseDto create(StudentRequestDto studentRequestDto) {

        // Request DTO → Entity
        Student student = StudentMapper.toEntity(studentRequestDto);

        // Save Entity
        Student savedStudent = studentRepository.save(student);

        // Entity → Response DTO
        return StudentMapper.toResponse(savedStudent);
    }


    // GET ALL
    @Override
    public List<StudentResponseDto> getAll() {

        List<Student> students = studentRepository.findAll();

        return students.stream()
                .map(StudentMapper::toResponse)
                .toList();
    }


    // GET BY ID
    @Override
    public Optional<StudentResponseDto> getById(Long id) {

        return studentRepository.findById(id)
                .map(StudentMapper::toResponse);
    }


    // UPDATE
    @Override
    public StudentResponseDto update(
            Long id,
            StudentRequestDto studentRequestDto) {

        // Database se existing Entity
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        // Request DTO → Existing Entity
        existingStudent.setName(studentRequestDto.getName());
        existingStudent.setEmail(studentRequestDto.getEmail());
        existingStudent.setAge(studentRequestDto.getAge());
        existingStudent.setRollNo(studentRequestDto.getRollNo());
        existingStudent.setSubject(studentRequestDto.getSubject());
        existingStudent.setPhoneNumber(studentRequestDto.getPhoneNumber());
        existingStudent.setAddress(studentRequestDto.getAddress());

        // Save updated Entity
        Student updatedStudent =
                studentRepository.save(existingStudent);

        // Entity → Response DTO
        return StudentMapper.toResponse(updatedStudent);
    }


    // DELETE
    @Override
    public void delete(Long id) {

        studentRepository.deleteById(id);
    }
}