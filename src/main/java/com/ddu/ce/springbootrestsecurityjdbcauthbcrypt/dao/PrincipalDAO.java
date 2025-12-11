package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.dao;

import java.util.List;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Principal;

public interface PrincipalDAO {

	public List<Principal> findAll();
	
	public Principal findById(int theId);
	
	public void save(Principal theEmployee);
	
	public void deleteById(int theId);
	
}
