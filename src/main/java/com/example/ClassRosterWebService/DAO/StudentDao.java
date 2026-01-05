package com.example.ClassRosterWebService.DAO;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.example.ClassRosterWebService.Entity.Student;

public interface StudentDao {

    Student getStudentById(int id);

    List<Student> getAllStudents();

    @Transactional
    Student addStudent(Student student);

    void updateStudent(Student student);

    void deleteStudentById(int id);
}
