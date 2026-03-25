package com.example.NewProject1.StudentRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.NewProject1.StudentEntity.Subject;

public interface SubjectRepo extends JpaRepository<Subject,Integer>{
    
}
