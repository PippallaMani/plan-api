package com.mani.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mani.bindings.ActivateAccount;
import com.mani.bindings.LogIn;
import com.mani.bindings.User;
import com.mani.service.UserMgmtService;

@RestController
public class UserRestController {
	@Autowired
	private UserMgmtService service;

	@PostMapping("/user")
	public ResponseEntity<String> userReg(@RequestBody User user) {
		boolean saveUser = service.saveUser(user);
		if (saveUser) {
			return new ResponseEntity<>("User registration success ", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<>("user Registration failed", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@PostMapping("/activate")
	public ResponseEntity<String> activateAccount(@RequestBody ActivateAccount acc) {
		boolean activateUserAcc = service.activateUserAcc(acc);
		if (activateUserAcc) {
			return new ResponseEntity<>("Account Activated", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Invvalid credentials", HttpStatus.BAD_REQUEST);

		}
	}

	@GetMapping("users")
	public ResponseEntity<List<User>> getAllUsers() {
		List<User> allUsers = service.getAllUsers();
		return new ResponseEntity<>(allUsers, HttpStatus.OK);
	}

	@GetMapping("user/{userId}")
	public ResponseEntity<User> getUserById(@PathVariable Integer userId) {
		User userById = service.getUserById(userId);
		return new ResponseEntity<>(userById, HttpStatus.OK);
	}

	@DeleteMapping("user/{userId}")
	public ResponseEntity<String> deleteUserById(@PathVariable Integer userId) {
		boolean deleteUserById = service.deleteUserById(userId);
		if (deleteUserById) {
			return new ResponseEntity<>("deleted", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("failed", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("status/{userId}/{status}")
	public ResponseEntity<String> statusChange(@PathVariable Integer userId, @PathVariable String status) {
		boolean changeAccountStatus = service.changeAccountStatus(userId, status);
		if (changeAccountStatus) {
			return new ResponseEntity<>("status changed", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("status failed", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/login")
	public ResponseEntity<String> logIn(@RequestBody LogIn login) {
		String logIn = service.logIn(login);
		return new ResponseEntity<>(logIn, HttpStatus.OK);
	}

	@GetMapping("forgot/{email}")
	public ResponseEntity<String> forgotPwd(@PathVariable String email) {
		String forgotPwd = service.forgotPwd(email);
		return new ResponseEntity<>(forgotPwd, HttpStatus.OK);
	}
}
