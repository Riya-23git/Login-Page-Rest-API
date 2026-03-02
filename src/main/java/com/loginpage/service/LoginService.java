package com.loginpage.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.loginpage.model.LoginModel;
import com.loginpage.repository.LoginRepository;

@Service
public class LoginService {
	
	@Autowired
	LoginRepository loginRepository; 
	
	public void save(LoginModel loginModule) {
		 loginRepository.save(loginModule);
	}
	
	
	public List<LoginModel> getAlldetail() {
		List<LoginModel>  getLoginModel=loginRepository.findAll();
		return getLoginModel;
		
	}
	
	public void deleteById(Long id) {
		loginRepository.deleteById(id);
		
	}
	
	public void updateData(Long id,LoginModel loginModel) {
	 LoginModel log=loginRepository.findById(id).get();
	 log.setUsername(loginModel.getUsername());
	 log.setPassword(loginModel.getPassword());
	 log.setEmail(loginModel.getEmail());
	  loginRepository.save(log);
		
		
	}
	
	 public LoginModel findByUsername(String username) {
	        return loginRepository.findByUsername(username);
	    }
	
	 
	 
	 
	 
	public boolean authenticate(String username, String password) {
	    LoginModel user = loginRepository.findByUsername(username);
	    if (user != null && user.getPassword().equals(password)) {
	        return true;
	    }
	    return false;
	}
	
	
}