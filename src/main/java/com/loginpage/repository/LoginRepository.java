package com.loginpage.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loginpage.model.LoginModel;

@Repository
public interface LoginRepository extends JpaRepository<LoginModel, Long> {
	  LoginModel findByUsername(String username);
	 
	 //table findBy
//SELECT * FROM login_model WHERE username = ?; 
}