package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.service.registration_service;

@Controller
@RestController 
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")

public class registration_controller {
	final registration_service service;

	registration_controller(registration_service service) {
		this.service = service;
	}
	@PostMapping("/registration")
	public String registration(@RequestBody registration r) {
		return service.registration(r);
	}
	@PostMapping("/registrations")
	public String registrations(@RequestBody ArrayList<registration>reg) {
		return service.registrations(reg);
	}
	@DeleteMapping("/deleteregister/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
	@DeleteMapping("/deleteregisteremail/{email}")
	public String deletebyemail(@PathVariable String email) {
		return service.deletebyemail(email);
	}
	@DeleteMapping("/deleteregisterusername/{username}")
	public String deletebyusername(@PathVariable String username) {
		return service.deletebyusername(username);
	}
	@DeleteMapping("/deleteregistermobilenumber/{mobilenumber}")
	public String deletebymobilenumber(@PathVariable Long mobilenumber) {
		return service.deletebymobilenumber(mobilenumber);
	}
	@GetMapping("/registerid/{id}")
	public  Optional<registration>registrationdatabyid(@PathVariable Integer id){
		return service.registrationdatabyid(id);
	}
	@GetMapping("/registerusername/{username}")
	public registration registrationdatabyusername(@PathVariable String username) {
		return service.registrationdatabyusername(username);
	}
	@GetMapping("/registermobilenumber/{mobilenumber}")
	public registration registrationdatabynumber(@PathVariable Long mobilenumber) {
		return service.registrationdatabynumber(mobilenumber);
	}
	@GetMapping("/registeremail/{email}")
	public registration registrationdatabyemail(@PathVariable String email) {
		return service.registrationdatabyemail(email);
	}
	@GetMapping("/registrationsdata")
	public List<registration> getalldetails(){
		return service.getalldetails();
	
	}  
	@PutMapping("/updateid/{id}")
	public String updateregistrationbyid(@PathVariable Integer id,@RequestBody registration r) {
		return service.updateregistrationbyid(id, r);
		
	}
}
