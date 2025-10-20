package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserEntity;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
//	@GetMapping
//	public String getUsers() {
//		return "Hello World!";
//	}
	
//	@GetMapping
//	public List<User> getUsers(){
//		return Arrays.asList(new User(1L,"john","john@gmail.com"),new User(2L,"joe","joe@gmail.com"),new User(3L,"alice","alice@gmail.com"));
//	}
	
	@GetMapping
	public List<UserEntity> getUsers(){
		return userRepo.findAll();
	}
	
	@PostMapping
	public UserEntity createUser(@RequestBody UserEntity user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepo.save(user);
	}
	
	@GetMapping("/{id}")
	public UserEntity getUserById(@PathVariable Long id) {
		return userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("user not found with this id:"+id));
	}
	
	@GetMapping("/name/{name}")
	public List<UserEntity> findByName(@PathVariable String name){
		return userRepo.findByName(name);
	}
	
	@PutMapping("/{id}")
	public UserEntity updateUser(@PathVariable Long id,@RequestBody UserEntity user) {
		UserEntity userdata = userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("user not found with this id:"+id));
		userdata.setEmail(user.getEmail());
		userdata.setName(user.getName());
		return userRepo.save(userdata);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id){
		UserEntity userdata = userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("user not with this id: "+id));
		userRepo.delete(userdata);
		return ResponseEntity.ok().build();
	}
}
