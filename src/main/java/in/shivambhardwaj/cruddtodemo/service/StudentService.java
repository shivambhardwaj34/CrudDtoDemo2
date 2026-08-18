package in.shivambhardwaj.cruddtodemo.service;

import in.shivambhardwaj.cruddtodemo.dto.requestDto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.responseDto.StudentResponseDto;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    StudentResponseDto create(StudentRequestDto studentRequestDto);

    List<StudentResponseDto> getAll();

    Optional<StudentResponseDto> getById(Long id);

    StudentResponseDto update(Long id, StudentRequestDto studentRequestDto);

    void delete(Long id);
}