package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Teacher;

@Repository
public class TeacherDAOJpaImpl implements TeacherDAO {

	private EntityManager entityManager;
	
	@Autowired
	public TeacherDAOJpaImpl(EntityManager theEntityManager) {
		entityManager = theEntityManager;
	}
	
	@Override
	public List<Teacher> findAll() {

		// create a query
		TypedQuery<Teacher> theQuery = 
				entityManager.createQuery("from Teacher", Teacher.class);
		
		// execute query and get result list
		List<Teacher> teachers = theQuery.getResultList();
		
		// return the results		
		return teachers;
	}

	@Override
	public Teacher findById(int theId) {

		// get student
		Teacher theTeacher = 
				entityManager.find(Teacher.class, theId);
		
		// return student
		return theTeacher;
	}

	@Override
	public void save(Teacher theTeacher) {

		System.out.println("Before setting:-"+theTeacher.getId());
		
		// save or update the student
		Teacher dbTeacher = entityManager.merge(theTeacher);
				
		// update with id from db ... so we can get generated id for save/insert
		// theStudent.setId(dbStudent.getId());
		
		 System.out.println("After setting:-"+theTeacher.getId());
		
	}

	@Override
	public void deleteById(int theId) {

//		// retrieve the employee
//        Employee theEmployee = entityManager.find(Employee.class, theId);
//
//        // delete the student
//        entityManager.remove(theEmployee);
		
		// delete object with primary key
		Query theQuery = entityManager.createQuery(
							"delete from Teacher where id=:teacherId");
		
		theQuery.setParameter("teacherId", theId);
		
		theQuery.executeUpdate();
	}
}










