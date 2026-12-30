package com.example.demo.service_implimentation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Service;
import com.example.demo.models.navbar;
import com.example.demo.repository.navbar_repo;
import com.example.demo.service.navbar_service;
@Service
public class navbar_service_impli implements navbar_service {
final  navbar_repo repo;

    navbar_service_impli(navbar_repo repo) {
        this.repo = repo;
    }

	@Override
	public String navbar(navbar n) {
		repo.save(n);
		return "Successfully inserted";
	}

	@Override
	public String navbars(ArrayList<navbar> nav) {
		repo.saveAll(nav);
		return "Successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully deleted:"+id;
	}

	@Override
	public String deletebyalt(String alt) {
		repo.deleteByAlt(alt);
		return "Successfully deleted:"+alt;
	}

	@Override
	public String deletebydepartment(String dep) {
		repo.deleteByDepartment(dep);
		return "Successfully deleted:"+dep;
	}

	@Override
	public String deletebycourses(String courses) {
		repo.deleteByCourses(courses);
		return "Successfully deleted:"+courses;
	}

	@Override
	public Optional<navbar> fetchdatabyid(Integer id) {

		return repo.findById(id);
	}

	@Override
	public navbar fetchdatabyalt(String alt) {

		return repo.findByAlt(alt);
	}

	@Override
	public List<navbar> fetchdatabydepartment(String dep) {
		
		return repo.findByDepartment(dep); 
	}

	@Override
	public List<navbar> fetchdatabyfaculty(String faculty) {

		return repo.findByFaculty(faculty);
	}

	@Override
	public List<navbar> fetchdatabycourses(String courses) {
		
		return repo.findByCourses(courses); 
	}

	@Override
	public List<navbar> getalldetails() {
		
		return repo.findAll();
	}
}
