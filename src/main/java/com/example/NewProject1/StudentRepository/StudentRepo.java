package com.example.NewProject1.StudentRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.NewProject1.StudentEntity.Students;

public interface StudentRepo extends JpaRepository<Students,Integer>{


}