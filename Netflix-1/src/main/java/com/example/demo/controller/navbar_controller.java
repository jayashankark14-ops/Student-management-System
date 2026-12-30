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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.navbar;
import com.example.demo.service.navbar_service;
@Controller
@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class navbar_controller {
final navbar_service service;

    navbar_controller(navbar_service service) {
        this.service = service;
    }
    @PostMapping("/navbar")
    public String navbar(@RequestBody navbar n) {
    	return service.navbar(n);
    }
    @PostMapping("/navbars")
	public String navbars(@RequestBody ArrayList<navbar>nav) {
		return service.navbars(nav);
	}
    @DeleteMapping("/deletenavbar/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
    @DeleteMapping("/deletenavbaralt/{alt}")
	public String deletebyalt(@PathVariable String alt) {
		return service.deletebyalt(alt);
	}
    @DeleteMapping("/deletenavbardepartment/{department}")
	public String deletebydepartment(@PathVariable String dep) {
		return service.deletebydepartment(dep);
	}
    @DeleteMapping("/deletenavbarcourses/{courses}")
	public String deletebycourses(@PathVariable String courses) {
		return service.deletebycourses(courses);
	}
	@GetMapping("/navbarid/{id}")
	public Optional<navbar>fetchdatabyid(@PathVariable Integer id){
		return service.fetchdatabyid(id);
	}
	@GetMapping("/navbaralt/{alt}")
	public navbar fetchdatabyalt(@PathVariable String alt) {
		return service.fetchdatabyalt(alt);
	}
	@GetMapping("/navbardepartment/{department}")
	public List<navbar> fetchdatabydepartment(@PathVariable String dep) {
		return service.fetchdatabydepartment(dep);
	}
	@GetMapping("/navbarfaculty/{faculty}")
	public List<navbar> fetchdatabyfaculty(@PathVariable String faculty) {
		return service.fetchdatabyfaculty(faculty);
	}
	@GetMapping("/navbarcourses/{courses}")
	public List<navbar> fetchdatabycourses(@PathVariable String courses) {
		return service.fetchdatabycourses(courses);
	}
	@GetMapping("/navbarsdata")
	public List<navbar> getalldetails(){
		return service.getalldetails();
	}


}
