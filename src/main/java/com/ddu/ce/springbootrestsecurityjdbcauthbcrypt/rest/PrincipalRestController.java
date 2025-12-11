package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Principal;
import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.service.PrincipalService;

@RestController
@RequestMapping("/api")
public class PrincipalRestController {

	private PrincipalService principalService;
	
	@Autowired
	public PrincipalRestController(PrincipalService theEmployeeService) {
		principalService = theEmployeeService;
	}
	
	// expose "/employees" and return list of employees
	@GetMapping("/principal")
	public List<Principal> findAll() {
		return principalService.findAll();
	}

	// add mapping for GET /employees/{employeeId}
	
	@GetMapping("/principal/{employeeId}")
	public Principal getPrincipal(@PathVariable int employeeId) {
		
		Principal theEmployee = principalService.findById(employeeId);
		
		if (theEmployee == null) {
			throw new RuntimeException("Principal id not found - " + employeeId);
		}
		
		return theEmployee;
	}
	
	// add mapping for POST /employees - add new employee
	
	@PostMapping("/principal")
	public Principal addPrincipal(@RequestBody Principal theEmployee) {
		
		// also just in case they pass an id in JSON ... set id to 0
		// this is to force a save of new item ... instead of update
		
		theEmployee.setId(0);
		
		principalService.save(theEmployee);
		
		return theEmployee;
	}
	
	// add mapping for PUT /employees - update existing employee
	
	@PutMapping("/principal")
	public Principal updatePrincipal(@RequestBody Principal theEmployee) {
		
		principalService.save(theEmployee);
		
		return theEmployee;
	}
	
	// add mapping for DELETE /employees/{employeeId} - delete employee
	
	@DeleteMapping("/principal/{employeeId}")
	public String deletePrincipal(@PathVariable int employeeId) {
		
		Principal tempEmployee = principalService.findById(employeeId);
		
		// throw exception if null
		
		if (tempEmployee == null) {
			throw new RuntimeException("Principal id not found - " + employeeId);
		}
		
		principalService.deleteById(employeeId);
		
		return "Deleted Principal id - " + employeeId;
	}
	
}










