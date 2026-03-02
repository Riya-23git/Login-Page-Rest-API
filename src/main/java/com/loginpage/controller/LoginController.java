package com.loginpage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loginpage.model.LoginModel;
import com.loginpage.service.LoginService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/Loginpage")
public class LoginController {
	@Autowired
	LoginService loginService;
	
	@PostMapping("/save")
	public void postMethodName(@RequestBody LoginModel loginmodule) {
		 loginService.save(loginmodule);
	}	
	
	@GetMapping("/getAllDetails")
	public List<LoginModel> getAllDetails() {
		return loginService.getAlldetail();
	}
	
	@DeleteMapping("/deleteId/{id}")
	public void DeleteById(@PathVariable Long id) {
        loginService.deleteById(id);		
	}
	
	@PutMapping("/updateDate/{id}")
	public void UpdateData(@PathVariable Long id,@RequestBody LoginModel loginModel) {
		loginService.updateData(id, loginModel);
		
	}
	//authentication
	@PostMapping("/authenticate")
	public ResponseEntity<String> login(@RequestBody LoginModel login) {
		
		   if (login.getUsername().equals("admin") && login.getPassword().equals("admin123")) {
		        return ResponseEntity.ok("Admin Login Successful — You can view all users");
		    }
		
		 LoginModel user = loginService.findByUsername(login.getUsername());

		    if (user == null) {
		        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not registered");
		    }
		    
	    boolean authenticated = loginService.authenticate(login.getUsername(), login.getPassword());
	    if (authenticated) {
	        return ResponseEntity.ok("Login Successful");
	    } else {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invaild username and password");
	    }
	}
}