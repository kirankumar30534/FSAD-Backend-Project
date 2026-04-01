package com.SPA.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SPA.entity.Admin;
import com.SPA.repository.AdminRepository;

@Service
public class AdminServiceImp implements AdminService
{
	@Autowired
	private AdminRepository adminRepository;

	@Override
	public Admin verifyAdminLogin(String username, String password) {

		return adminRepository.findByUsernameAndPassword(username, password);

	}
	
	
	

}
