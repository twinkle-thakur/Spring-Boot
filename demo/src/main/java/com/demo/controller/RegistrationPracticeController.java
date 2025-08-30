package com.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.repository.RegistrationRepositoryPractice;

@RestController
@RequestMapping("/student/hostel/registration")
public class RegistrationPracticeController {
	@Autowired
private RegistrationRepositoryPractice repository;
	
	@PostMapping("/insert")
	public String insertData(@RequestBody RegistrationPractice registration) {
		repository.save(registration);
		return "Registration successfull";
	}
	
	@GetMapping("/delete")
	public String deleteById(@RequestParam(name="id") int id) {
		repository.deleteById(id);
		return "deleted successfully";
	}
	@GetMapping("/delete/id/{id}")
	 public ResponseEntity<Object> deteleById(@PathVariable(name="id") int id) {
		 Optional<RegistrationPractice> byId = repository.findById(id);
		 if(byId.isPresent()) {
			 repository.deleteById(id);
		return new ResponseEntity<>("Deleted",HttpStatus.OK) ;
		 }
		 return new ResponseEntity<Object>("not found",HttpStatus.NOT_FOUND);
		
	 }
	
	@DeleteMapping("/delete/id/{id}")
	public String deletById(@PathVariable int id) {
		repository.deleteById(id);
		return "delete";
	}
	
	//It gives all details in json format
	@GetMapping("/details")
	public List<RegistrationPractice> getDetails() {
		return repository.findAll();
	}
		
	@GetMapping("/getBy/id/{id}")
	public ResponseEntity<Object> getById(@PathVariable(name="id") int id) {
	 Optional<RegistrationPractice> byId = repository.findById(id);
	 if(byId.isPresent()) {
		 return new ResponseEntity<>(byId,HttpStatus.OK);
	 }
	 return new ResponseEntity<>("Student record not found",HttpStatus.NOT_FOUND);
	}
	
	
	
	@PutMapping("update/id/{id}/name/{name}")
	public String updateById(@PathVariable int id,@PathVariable String name , @RequestBody RegistrationPractice r) {
		Optional<RegistrationPractice> byId = repository.findById(id);
		if(byId.isPresent()) {
			RegistrationPractice p1 = byId.get();
			p1.setName(name);
		}
		repository.save(r);
		return "updated";
	}
	
	}
