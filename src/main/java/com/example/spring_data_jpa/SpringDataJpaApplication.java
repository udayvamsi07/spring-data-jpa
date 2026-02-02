package com.example.spring_data_jpa;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.spring_data_jpa.model.Student;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SpringDataJpaApplication.class, args);

		Student s1=context.getBean(Student.class);
		Student s2=context.getBean(Student.class);
		Student s3=context.getBean(Student.class);

		Studentrepo repo=context.getBean(Studentrepo.class);

		s1.setId(101);
		s1.setName("Alice");
		s1.setMarks(85);		

		s2.setId(102);
		s2.setName("Bob");
		s2.setMarks(90);

		s3.setId(103);
		s3.setName("Charlie");
		s3.setMarks(95);

		repo.save(s1);
		repo.save(s2);
		repo.save(s3);

	Optional<Student> s=repo.findById(103);

		System.out.println(repo.findAll());
		System.out.println(s.orElse(new Student()));

		System.out.println(repo.findByName("Alice"));


	}

}
