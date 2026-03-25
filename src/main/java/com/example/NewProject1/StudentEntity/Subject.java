package com.example.NewProject1.StudentEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Subject {

@Id
@GeneratedValue(strategy = GenerationType.AUTO)
 private int subject_id;

   private String subject_name;

   @ManyToOne
   @JoinColumn(name= "stdId")
   private Students students;
   

   


public int getSubject_id() {
    return subject_id;
}
public void setSubject_id(int subject_id) {
    this.subject_id = subject_id;
}
public Subject(int subject_id, String subject_name, Students students) {
    this.subject_id = subject_id;
    this.subject_name = subject_name;
    this.students = students;
}
public String getSubject_name() {
    return subject_name;
}
public void setSubject_name(String subject_name) {
    this.subject_name = subject_name;
}


@Override
public String toString() {
    return "Subject [subject_id=" + subject_id + ", subject_name=" + subject_name + "]";
}

public Subject() {
}
public Students getStudents() {
    return students;
}
public void setStudents(Students students) {
    this.students = students;
}
   

    
}
