package com.example.student.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.student.Modal.Student;
import com.example.student.Repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo){
        this.repo = repo;
    }

    public Student createStudent(Student student){
        return repo.save(student);
    }

    public List<Student> getAll(){
        return repo.findAll();
    }
    public Optional<Student> getStudentById(Integer id){
        return repo.findById(id);
    }

    public void deletingAll(){
        repo.deleteAll();
    }

    public void deletingIdValue(Integer id){
        repo.deleteById(id);
    }

    public Student updateByID(Integer id, Student student){
        Student existing = repo.findById(id).orElse(null);

        if(existing == null){
            return null;
        }else{
            existing.setName(student.getName());
            existing.setAge(student.getAge());
            existing.setEmail(student.getEmail());
            existing.setPhone(student.getPhone());

            return repo.save(existing);
        }
    }
}   
