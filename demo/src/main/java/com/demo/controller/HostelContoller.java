package com.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.repository.StudentRepository;

@RestController
public class HostelContoller {
	@Autowired
	private StudentRepository repository;

	@PostMapping("hostel/student/save")
	public String saveData(@RequestBody Student student) {
		System.out.println(student);
		repository.save(student);
		return "Data saved sucessfully";

	}

	@GetMapping("/hostel/student/get/id/{id}")
	public ResponseEntity<Object> test(@PathVariable(name = "id") int id) {
		Optional<Student> student = repository.findById(id);
		if (student.isPresent()) {
			return new ResponseEntity<>(student, HttpStatus.OK);

		} else {
			return new ResponseEntity<>("student record not found", HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping("/hostel/student/get/mobileNumber/{mobileNumber}")
	public ResponseEntity<Object> getStudentByMobileNumber(@PathVariable(name = "mobileNumber") String mobileNumber) {
		Optional<Student> student = repository.findByMobileNumber(mobileNumber);
		if (student.isPresent()) {
			return new ResponseEntity<>(student, HttpStatus.OK);

		} else {
			return new ResponseEntity<>("student record not found", HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping("/hostel/student/get/fatherMobileNumber/{fatherMobileNumber}")
	public ResponseEntity<Object> getStudentByFatherMobileNumber(@PathVariable(name = "fatherMobileNumber") String fatherMobileNumber) {
		Optional<Student> student = repository.findByFatherMobileNumber(fatherMobileNumber);
		if (student.isPresent()) {
			return new ResponseEntity<>(student, HttpStatus.OK);

		} else {
			return new ResponseEntity<>("student record not found", HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("/hostel/student/delete")
	public String deleteById(@RequestParam(name = "id") int id) {
		repository.deleteById(id);
		return id + " deleted successfully";
	}

	@GetMapping("/hostel/student/delete/id/{id}")
	public String deleteBy(@PathVariable(name = "id") int id) {
		repository.deleteById(id);
		return id + " deleted successfully";
	}

}
