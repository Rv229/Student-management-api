package com.example.NewProject1.Controller;

import com.example.NewProject1.Service.StudentService;
import com.example.NewProject1.StudentEntity.Students;
import com.example.NewProject1.StudentRepository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


    @RestController
    public class controller {

        @Autowired
        private StudentRepo studentrepo;
        @Autowired
        StudentService studentService;

        @PostMapping("create")
        public Students createstudent(@RequestBody Students students) {
            return studentrepo.save(students);

        }

        @GetMapping("read")
        public List<Students> retrieveStudents() {
            return studentrepo.findAll();
        
        }

        @GetMapping("byId/{id}")
        public Students getById(@PathVariable int id) {
           return  studentService.getById(id);

        }

        @PutMapping("by/{id}")
        public Students updateStudent(@PathVariable int id, @RequestBody Students students) {
            Students existStudent = studentrepo.findById(id).get();
            existStudent.setName(students.getName());
            existStudent.setEmail(students.getEmail());
            return studentrepo.save(existStudent);

        }

        @DeleteMapping("delete/{id}")
        public void deleteStudent(@PathVariable int id) {
            Students st = studentrepo.findById(id).get();
            studentrepo.delete(st);
            
        }

    }