package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.dao;

import java.util.List;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Student;

public interface StudentDAO {

	public List<Student> findAll();
	
	public Student findById(int theId);
	
	public void save(Student theStudent);
	
	public void deleteById(int theId);
	
}
