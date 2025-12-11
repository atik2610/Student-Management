package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Principal;

@Repository
public class PrincipalDAOJpaImpl implements PrincipalDAO {

	private EntityManager entityManager;
	
	@Autowired
	public PrincipalDAOJpaImpl(EntityManager theEntityManager) {
		entityManager = theEntityManager;
	}
	
	@Override
	public List<Principal> findAll() {

		// create a query
		TypedQuery<Principal> theQuery = 
				entityManager.createQuery("from Principal", Principal.class);
		
		// execute query and get result list
		List<Principal> employees = theQuery.getResultList();
		
		// return the results		
		return employees;
	}

	@Override
	public Principal findById(int theId) {

		// get employee
		Principal theEmployee = 
				entityManager.find(Principal.class, theId);
		
		// return employee
		return theEmployee;
	}

	@Override
	public void save(Principal theEmployee) {

		System.out.println("Before setting:-"+theEmployee.getId());
		
		// save or update the employee
		Principal dbEmployee = entityManager.merge(theEmployee);
				
		// update with id from db ... so we can get generated id for save/insert
		// theEmployee.setId(dbEmployee.getId());
		
		 System.out.println("After setting:-"+theEmployee.getId());
		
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
							"delete from Principal where id=:employeeId");
		
		theQuery.setParameter("employeeId", theId);
		
		theQuery.executeUpdate();
	}
}










