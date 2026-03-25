package com.example.NewProject1.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.NewProject1.Service.SubjectService;
import com.example.NewProject1.StudentEntity.Subject;
import com.example.NewProject1.StudentRepository.SubjectRepo;
@Service
public class Subjectimpl implements SubjectService {
    @Autowired
     SubjectRepo  subjectRepository;

    @Override
    public Subject createSubject(Subject subject) {
        return subjectRepository.save(subject);
       
    }

    @Override
    public Subject getSubjectById(Integer id) {
        return subjectRepository.findById(id).get();
    }

    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @Override
    public Subject updateSubject(Integer id, Subject subject) {
        Subject sub = subjectRepository.findById(id).get();
        sub.setSubject_name(subject.getSubject_name());
        return subjectRepository.save(sub);
    
    }

    @Override
    public void deleteSubject(Integer id) {
        subjectRepository.deleteById(id);
        
    }
 
  
    
}
