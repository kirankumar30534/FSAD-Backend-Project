package com.SPA.service;

import com.SPA.entity.Admin;

public interface AdminService {
	
	public Admin verifyAdminLogin(String username,String password);

}
