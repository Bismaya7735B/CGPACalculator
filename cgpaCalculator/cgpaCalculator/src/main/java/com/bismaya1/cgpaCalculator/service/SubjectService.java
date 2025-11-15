package com.bismaya1.cgpaCalculator.service;

import com.bismaya1.cgpaCalculator.entity.Subject;
import com.bismaya1.cgpaCalculator.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;

    public List<Subject> getAllSubjects()
    {
        return subjectRepository.findAll();
    }
    public Subject saveSubject(Subject subject){
        return subjectRepository.save(subject);
    }
    public void deleteSubject(Long id){
        subjectRepository.deleteById(id);
    }
    public double calculateCGPA(){
        List<Subject> subjects=subjectRepository.findAll();
        double totalPoints=0;
        int totalCredits=0;
        for(Subject subject:subjects){
            totalPoints+=getGradePoint(subject.getGrade())*subject.getCredit();
            totalCredits+=subject.getCredit();
        }
        return totalCredits==0?0:totalPoints/totalCredits ;
    }

    private double getGradePoint(String grade) {
        switch (grade){
            case "O": return 10;
            case "A": return 9;
            case "B":return 8;
            case "C":return 7;
            case "D":return 6;
            case "F":return 0;
            default: return 0;
        }
    }

}
