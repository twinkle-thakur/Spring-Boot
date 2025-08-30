package com.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.demo.controller.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	public Optional<Student> findByMobileNumber(String mobileNumber);
	@Query("select s from Student s where s.fatherMobileNumber=:fatherMobileNumber")
	public Optional<Student> findByFatherMobileNumber(@Param("fatherMobileNumber") String fatherMobileNumber);
}
