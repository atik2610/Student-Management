package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.service;

import java.util.List;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Teacher;

public interface TeacherService {

	public List<Teacher> findAll();
	
	public Teacher findById(int theId);
	
	public void save(Teacher theTeacher);
	
	public void deleteById(int theId);

}
