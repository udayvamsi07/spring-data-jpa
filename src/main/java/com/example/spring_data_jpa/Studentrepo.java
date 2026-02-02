package com.example.spring_data_jpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.spring_data_jpa.model.Student;
@Repository
public interface Studentrepo extends JpaRepository<Student, Integer> 
{
@Query("SELECT s FROM Student s WHERE s.name = ?1")
List<Student> findByName(String name);
}
