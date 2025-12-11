package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Student;

@Repository
public class StudentDAOJpaImpl implements StudentDAO {

	private EntityManager entityManager;
	
	@Autowired
	public StudentDAOJpaImpl(EntityManager theEntityManager) {
		entityManager = theEntityManager;
	}
	
	@Override
	public List<Student> findAll() {

		// create a query
		TypedQuery<Student> theQuery = 
				entityManager.createQuery("from Student", Student.class);
		
		// execute query and get result list
		List<Student> students = theQuery.getResultList();
		
		// return the results		
		return students;
	}

	@Override
	public Student findById(int theId) {

		// get student
		Student theStudent = 
				entityManager.find(Student.class, theId);
		
		// return student
		return theStudent;
	}

	@Override
	public void save(Student theStudent) {

		System.out.println("Before setting:-"+theStudent.getId());
		
		// save or update the student
		Student dbStudent = entityManager.merge(theStudent);
				
		// update with id from db ... so we can get generated id for save/insert
		// theStudent.setId(dbStudent.getId());
		
		 System.out.println("After setting:-"+theStudent.getId());
		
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
							"delete from Student where id=:studentId");
		
		theQuery.setParameter("studentId", theId);
		
		theQuery.executeUpdate();
	}
}










