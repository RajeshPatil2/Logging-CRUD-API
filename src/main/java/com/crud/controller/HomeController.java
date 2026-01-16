package com.crud.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.crud.model.Users;
import com.crud.serviceI.UserService;

@RestController
public class HomeController {

	@Autowired
	UserService us;

	private static final Logger LOGGER = LoggerFactory.getLogger(HomeController.class);

	@PostMapping("/users")
	public Users createUser(@RequestBody Users user) {

		LOGGER.info("creating new user");
		return us.postData(user);
	}

	@GetMapping("/users")
	public List<Users> getAllUsers() {
		LOGGER.info("Fetching all users");
		return us.getAllData();
	}

	@GetMapping("/users/{id}")
	public Optional<Users> getUserById(@PathVariable Long id) {
		Optional<Users> user = us.getsingleData(id);
		return user;
	}

	@PutMapping("/users/{id}")
	public String updateData(@PathVariable Long id, @RequestBody Users u) {
		Users users = us.updateSingleRecord(id, u);
		return  "Update Single Data " + id;
	}
	
	@DeleteMapping("/users/{id}")
	public String deleteData(@PathVariable Long id)
	{
		us.deleteSingleRecord(id);
		return "Delete Single Record for  : "+ id;		
	}
	
	
}
