package com.example.demo.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.demo.models.navbar;
public interface navbar_service {
	public String navbar(navbar n);
	public String navbars(ArrayList<navbar>nav);
	public String deletebyid(Integer id);
	public String deletebyalt(String alt);
	public String deletebydepartment(String dep);
	public String deletebycourses(String courses);
	
	public Optional<navbar>fetchdatabyid(Integer id);
	public navbar fetchdatabyalt(String alt);
	public List<navbar> fetchdatabydepartment(String dep);
	public List<navbar> fetchdatabyfaculty(String faculty);
	public List<navbar>fetchdatabycourses(String courses);
	public List<navbar> getalldetails();

}
