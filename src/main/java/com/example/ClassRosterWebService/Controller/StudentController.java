package com.example.ClassRosterWebService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.ClassRosterWebService.DAO.StudentDao;
import com.example.ClassRosterWebService.Entity.Student;

import jakarta.validation.Valid;

@Controller
public class StudentController {

    @Autowired
    StudentDao studentDao;

    @GetMapping("students")
    public String displayStudents(Model model) {
        model.addAttribute("students", studentDao.getAllStudents());
        model.addAttribute("student", new Student());
        return "students";
    }

    @PostMapping("addStudent")
    public String addStudent(
            @Valid @ModelAttribute("student") Student student,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("students", studentDao.getAllStudents());
            return "students";
        }

        studentDao.addStudent(student);
        return "redirect:/students";
    }

    @PostMapping("deleteStudent")
    public String deleteStudent(@ModelAttribute("id") int id) {
        studentDao.deleteStudentById(id);
        return "redirect:/students";
    }
}
