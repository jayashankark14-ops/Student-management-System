package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.navbar;

public interface navbar_repo extends JpaRepository<navbar, Integer> {

	void deleteByAlt(String alt);

	void deleteByDepartment(String dep);

	void deleteByCourses(String courses);

	navbar findByAlt(String alt);

	List<navbar> findByDepartment(String dep);

	List<navbar> findByFaculty(String faculty);

	List<navbar> findByCourses(String courses);

}
