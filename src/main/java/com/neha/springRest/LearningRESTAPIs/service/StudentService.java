package com.neha.springRest.LearningRESTAPIs.service;

import com.neha.springRest.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.neha.springRest.LearningRESTAPIs.dto.StudentDto;
import com.neha.springRest.LearningRESTAPIs.entity.Student;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents() ;

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePArtialStudent(Long id, Map<String, Object> updates);
}

