package com.example.demo.service_implimentation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.demo.models.registration;
import com.example.demo.repository.registration_repo;
import com.example.demo.service.registration_service;
@Service
public class registration_service_impli implements registration_service {
	
	final registration_repo repos;

	registration_service_impli(registration_repo repos) {
		this.repos = repos;
	}
	@Override
	public String registration(registration r) {
		repos.save(r);
		return "Successfully inserted";
	}
	
	@Override
	public String registrations(ArrayList<registration> reg) {
		repos.saveAll(reg);
		return "Succesfully inserted";
	}
	@Override
	public String deletebyid(Integer id) {
		repos.deleteById(id);
		return "Succesfully Deleted:"+id;
	}
	@Override
	public String deletebyemail(String email) {
		repos.deleteByEmail(email);
		return "Succesfully Deleted:"+email;
	}
	@Override
	public String deletebyusername(String username) {
		repos.deleteByUsername(username);
		return "Succesfully Deleted:"+username;
	}
	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repos.deleteByMobilenumber(mobilenumber);
		return null;
	}
	@Override
	public Optional<com.example.demo.models.registration> registrationdatabyid(Integer id) {
		
		return repos.findById(id);
	}
	@Override
	public registration registrationdatabyusername(String username) {
		
		return repos.findByUsername(username);
	}
	@Override
	public registration registrationdatabynumber(Long mobilenumber) {
		
		return repos.findByMobilenumber(mobilenumber);
	}
	@Override
	public registration registrationdatabyemail(String email) {
		
		return repos.findByEmail(email);
	}
	public List<registration> getalldetails(){
		return repos.findAll();
	}

}
