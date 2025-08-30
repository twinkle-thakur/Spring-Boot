package com.demo.service;

import org.springframework.stereotype.Service;
//loginService,logoutService
@Service("twinkleService")
public class LoginService implements MyService{
	public void test() {
		System.out.println("login service");
	}
}
