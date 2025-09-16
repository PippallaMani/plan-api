package com.mani.service;

import java.util.List;

import com.mani.bindings.ActivateAccount;
import com.mani.bindings.LogIn;
import com.mani.bindings.User;

public interface UserMgmtService {
	
	public boolean saveUser(User user);

	public boolean activateUserAcc(ActivateAccount activateAcc);

	public List<User> getAllUsers();

	public User getUserById(Integer userId);

	public boolean deleteUserById(Integer userId);

	public boolean changeAccountStatus(Integer userId, String accStatus);

	public String logIn(LogIn login);

	public String forgotPwd(String email);

}
