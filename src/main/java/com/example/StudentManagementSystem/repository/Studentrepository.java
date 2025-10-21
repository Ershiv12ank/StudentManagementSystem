package com.example.StudentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagementSystem.entity.Student;

public interface Studentrepository extends JpaRepository<Student,Integer> {
	

}
