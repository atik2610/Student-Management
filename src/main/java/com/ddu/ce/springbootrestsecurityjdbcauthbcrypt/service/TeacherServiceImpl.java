package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.dao.TeacherDAO;
import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Teacher;

@Service
public class TeacherServiceImpl implements TeacherService {

	private TeacherDAO teacherDAO;
	
	@Autowired
	public TeacherServiceImpl(@Qualifier("teacherDAOJpaImpl") TeacherDAO theTeacherDAO) {
		teacherDAO = theTeacherDAO;
	}
	
	@Override
	@Transactional
	public List<Teacher> findAll() {
		return teacherDAO.findAll();
	}

	@Override
	@Transactional
	public Teacher findById(int theId) {
		return teacherDAO.findById(theId);
	}

	@Override
	@Transactional
	public void save(Teacher theTeacher) {
		teacherDAO.save(theTeacher);
	}

	@Override
	@Transactional
	public void deleteById(int theId) {
		teacherDAO.deleteById(theId);
	}
}






