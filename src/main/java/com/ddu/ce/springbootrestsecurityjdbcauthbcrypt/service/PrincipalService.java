package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.service;

import java.util.List;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Principal;

public interface PrincipalService {

	public List<Principal> findAll();
	
	public Principal findById(int theId);
	
	public void save(Principal theEmployee);
	
	public void deleteById(int theId);

}
