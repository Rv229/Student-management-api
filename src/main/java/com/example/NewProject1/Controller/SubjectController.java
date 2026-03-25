package com.example.NewProject1.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.NewProject1.StudentEntity.Students;
import com.example.NewProject1.StudentEntity.Subject;
import com.example.NewProject1.StudentRepository.StudentRepo;
import com.example.NewProject1.StudentRepository.SubjectRepo;

@RestController
public class SubjectController {
@Autowired
    SubjectRepo subjectrepo;

    @Autowired
    StudentRepo studentRepo;
    

    @PostMapping("createsubject/{id}")
    public Subject CreateSubject( @RequestBody Subject subject ,@PathVariable int id){
        Students std= studentRepo.findById(id).get();
        subject.setStudents(std);
        return subjectrepo.save(subject);

    }
    @GetMapping("subjects")
    public List<Subject> allSubjects(){
        return subjectrepo.findAll();

        

        
        
    }
    
    
}
