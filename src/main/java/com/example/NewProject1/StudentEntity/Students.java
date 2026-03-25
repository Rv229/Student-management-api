package com.example.NewProject1.StudentEntity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Students {
    private String name;
    
    @Id
    private int rollno;
    
    private String email;

    @OneToMany(mappedBy = "students", cascade = CascadeType.ALL)
    private List<Subject> subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public Students(String name, int rollno, String email) {
        this.name = name;
        this.rollno = rollno;
        this.email = email;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Students() {
    }

    @Override
    public String toString() {
        return "Students [name=" + name + ", rollno=" + rollno + ", email=" + email + "]";
    }
}
