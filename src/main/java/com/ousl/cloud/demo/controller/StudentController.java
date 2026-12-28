package com.ousl.cloud.demo.controller;

import com.ousl.cloud.demo.dto.StudentDto;
import com.ousl.cloud.demo.model.Student;
import com.ousl.cloud.demo.repository.StudentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Convert Entity to DTO
    private StudentDto convertToDto(Student student) {
        return new StudentDto(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
    }

    // Get all students
    @GetMapping
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        return convertToDto(student);
    }

    // Add a new student
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDto addStudent(@RequestBody StudentDto studentDto) {

        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setCourse(studentDto.getCourse());

        Student savedStudent = studentRepository.save(student);

        return convertToDto(savedStudent);
    }

    // Update student
    @PutMapping("/{id}")
    public StudentDto updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDto studentDto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setCourse(studentDto.getCourse());

        Student updatedStudent = studentRepository.save(student);

        return convertToDto(updatedStudent);
    }

    // Delete student
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {

        if (!studentRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Student not found");
        }

        studentRepository.deleteById(id);
    }
}