package com.bismaya1.cgpaCalculator.controller;

import com.bismaya1.cgpaCalculator.entity.Subject;
import com.bismaya1.cgpaCalculator.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping
    public List<Subject> getAllSubjects()
    {
        return subjectService.getAllSubjects();
    }
    @PostMapping
    public Subject saveSubject(@RequestBody Subject subject)
    {
        return subjectService.saveSubject(subject);
    }
    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable Long id)
    {
        subjectService.deleteSubject(id);
    }

    @GetMapping("/cgpa")
    public double calculateCGPA(){
        return subjectService.calculateCGPA();
    }
}
