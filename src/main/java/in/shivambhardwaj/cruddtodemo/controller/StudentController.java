package in.shivambhardwaj.cruddtodemo.controller;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.StudentResponseDto;
import in.shivambhardwaj.cruddtodemo.service.StudentService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    // CREATE
    @PostMapping
    public ResponseEntity<StudentResponseDto> create(
            @RequestBody StudentRequestDto studentRequestDto) {

        StudentResponseDto createdStudent =
                studentService.create(studentRequestDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }


    // GET ALL
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAll() {

        List<StudentResponseDto> allStudent =
                studentService.getAll();

        return ResponseEntity.ok(allStudent);
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(
            @PathVariable Long id) {

        Optional<StudentResponseDto> student =
                studentService.getById(id);

        return student
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> update(
            @PathVariable Long id,
            @RequestBody StudentRequestDto studentRequestDto) {

        StudentResponseDto updatedStudent =
                studentService.update(id, studentRequestDto);

        return ResponseEntity.ok(updatedStudent);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        studentService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}