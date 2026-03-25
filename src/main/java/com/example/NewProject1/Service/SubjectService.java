package com.example.NewProject1.Service;

import java.util.List;

import com.example.NewProject1.StudentEntity.Subject;

public  interface SubjectService {

    // Create Subject 
    
    Subject createSubject(Subject subject);
 
    // Retrieve a subject by its ID

    Subject getSubjectById(Integer id);
 
    // Retrieve all subjects

    List<Subject> getAllSubjects();
 
    // Update an existing subject

    Subject updateSubject(Integer id, Subject subject);
 
    // Delete a subject by its ID

    void deleteSubject(Integer id);
 
    
}
