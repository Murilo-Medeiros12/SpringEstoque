package com.ProjetoLogimMurilo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoLogimMurilo.entity.Login;


public interface LoginRepository extends JpaRepository<Login, Long> {
	
	List <Login> findByName (String name); 
	
	List <Login> findByPassword (String password); 
	Login findByUsername(String username);
	
}