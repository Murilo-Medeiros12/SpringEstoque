package com.ProjetoLogimMurilo.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ProjetoLogimMurilo.entity.Login;
import com.ProjetoLogimMurilo.repository.LoginRepository;

@Service
public class LoginService {
	final private LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}
	
	public List<Login> buscarTodosLogin(){
		return loginRepository.findAll();
	}
	
	public Login buscarLoginPorId(Long id){
		  Optional <Login> login = loginRepository.findById(id);
	        return login.orElse(null);
	}
	
	public Login salvarLogin(Login atLogin) {
		return loginRepository.save(atLogin);
	}
	
	public Login atualizarLogin(Long id, Login atLogin) {
		Optional <Login> exeLogin = loginRepository.findById(id);
		if(exeLogin.isPresent()) {
			Login login =exeLogin.get();
			BeanUtils.copyProperties(atLogin, login, "id");
			return loginRepository.save(login);
		}
		
			return null;
		
	}
	
	public Boolean apagarLogin(Long id) {
		Optional<Login> exeLogin = loginRepository.findById(id);
		if(exeLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;
	}
	
	public Login authenticate(String username, Object object) {
		Login user = loginRepository.findByUsername(username);
		
		if(user != null && user.getPassword().equals(object)) {
			return user;
		}
		return null;
	}
}