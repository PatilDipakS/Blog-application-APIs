package com.uncia.blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uncia.blog.payloads.ApiResponse;
import com.uncia.blog.payloads.UserDto;
import com.uncia.blog.service.UserService;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/user")
public class UserController {
	
	
	@Autowired
	UserService userServ;
	
	@PostMapping("/create")
	public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
		UserDto userDtoSaved = this.userServ.createUser(userDto);
		return new ResponseEntity<UserDto>(userDtoSaved, HttpStatus.CREATED);
	}
	
	@PostMapping("/update/{id}")
	public ResponseEntity<UserDto> updateUser( @PathVariable("id") Long id, @Valid @RequestBody UserDto userDto){
		UserDto updateUser = this.userServ.updateUser(id, userDto); 
		return new ResponseEntity<UserDto>(updateUser,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ApiResponse> deleteUser(@PathVariable("id") Long id){
		 this.userServ.deleteUser(id);
		return new ResponseEntity<ApiResponse>(new ApiResponse("User Deleted Succesfully", true),HttpStatus.OK);

	}
	
	@DeleteMapping("/delete/all")
	public ResponseEntity<ApiResponse> deleteUserAll(){
		 this.userServ.deleteAllUser();
		return new ResponseEntity<ApiResponse>(new ApiResponse("All User Deleted Succesfully", true),HttpStatus.OK);

	}
	
	@GetMapping("/read/{id}")
	public ResponseEntity<UserDto> getUser(@PathVariable("id") Long id){
		UserDto getUser = this.userServ.getUser(id); 
		return new ResponseEntity<UserDto>(getUser,HttpStatus.OK);
		
	}
	
	@GetMapping("/read/all")
	public ResponseEntity <List<UserDto>> getAllUser(){
		List<UserDto> getUser = this.userServ.getAllUser(); 
		return new ResponseEntity<List<UserDto>>(getUser,HttpStatus.OK);
		
	}
}
