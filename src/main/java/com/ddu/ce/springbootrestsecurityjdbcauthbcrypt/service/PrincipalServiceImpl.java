package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.dao.PrincipalDAO;
import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Principal;

@Service
public class PrincipalServiceImpl implements PrincipalService {

	private PrincipalDAO principalDAO;
	
	@Autowired
	public PrincipalServiceImpl(@Qualifier("principalDAOJpaImpl") PrincipalDAO theEmployeeDAO) {
		principalDAO = theEmployeeDAO;
	}
	
	@Override
	@Transactional
	public List<Principal> findAll() {
		return principalDAO.findAll();
	}

	@Override
	@Transactional
	public Principal findById(int theId) {
		return principalDAO.findById(theId);
	}

	@Override
	@Transactional
	public void save(Principal theEmployee) {
		principalDAO.save(theEmployee);
	}

	@Override
	@Transactional
	public void deleteById(int theId) {
		principalDAO.deleteById(theId);
	}
}






