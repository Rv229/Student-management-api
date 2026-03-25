package com.example.NewProject1.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.NewProject1.Exception.ResourceNotFoundException;
import com.example.NewProject1.Service.StudentService;
import com.example.NewProject1.StudentEntity.Students;
import com.example.NewProject1.StudentRepository.StudentRepo;
@Service
public class StudentImpl implements StudentService {
    @Autowired
StudentRepo repo;
    @Override
    public Students getById(int id){
     return repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Students", id));

        
    }
    @Override
    public Students create(Students students) {
       return repo.save(students);
    }
    @Override
    public List<Students> getAllStudents() {
        return repo.findAll();
        
    }
    
    
}
