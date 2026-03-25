package com.example.NewProject1.Service;

import java.util.List;

import com.example.NewProject1.StudentEntity.Students;

public interface StudentService{
  public Students create(Students students);  

public Students getById(int id);
public List<Students> getAllStudents();


  
    
}
