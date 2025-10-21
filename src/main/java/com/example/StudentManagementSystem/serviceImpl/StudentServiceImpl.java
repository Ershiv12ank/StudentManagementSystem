package com.example.StudentManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StudentManagementSystem.entity.Student;
import com.example.StudentManagementSystem.repository.Studentrepository;
import com.example.StudentManagementSystem.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private Studentrepository studentsRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentsRepository.findAll();
    }

    @Override
    public Student saveStudent(Student student) {
        return studentsRepository.save(student);
    }
    
    @Override
    public Student getById(int id) {
    	return studentsRepository.findById(id).get();
    }
    @Override
    public void deleteById(int id) {
    	studentsRepository.deleteById(id);
    }
}
