package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;

public interface registration_service {
	public String registration(registration r);
	public String registrations(ArrayList<registration>reg);
	public String deletebyid(Integer id);
	public String deletebyemail(String email);
	public String deletebyusername(String username);
	public String deletebymobilenumber(Long mobilenumber);
	
	public  Optional<registration>registrationdatabyid(Integer id);
	public registration registrationdatabyusername(String username);
	public registration registrationdatabynumber(Long mobilenumber);
	public registration registrationdatabyemail(String email);
	public List<registration> getalldetails();
	public String updateregistrationbyid(Integer id, registration r);
	
}
