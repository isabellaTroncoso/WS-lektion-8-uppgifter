package com.example.WebService_Uppgifter_Lektion_8;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public String checkStudent(Long id) {
        Optional<Student> student = studentRepository.findStudentById(id);

        if (student.isPresent()) {
            return "Student hittad: " + student.get().getFirstName();
        } else {
            return "Ingen student hittades med id: " + id;
        }
    }
}
