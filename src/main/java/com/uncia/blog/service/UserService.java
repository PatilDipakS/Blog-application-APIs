package com.uncia.blog.service;

import java.util.List;

import com.uncia.blog.payloads.UserDto;

//An interface in Java is a collection of abstract methods (methods without a body).
// write a abstract  method

public interface UserService {

	// Create User
	public UserDto createUser(UserDto userDto);

	// get user
	public UserDto getUser(Long id);

	// get all user
	public List<UserDto> getAllUser();

	// update user
	public UserDto updateUser(Long id, UserDto userDto);

	// delete User
	public void deleteUser(Long id);

	// delete all user
	public void deleteAllUser();

}
