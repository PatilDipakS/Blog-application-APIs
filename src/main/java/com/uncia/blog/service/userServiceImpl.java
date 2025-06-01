package com.uncia.blog.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uncia.blog.DtoConvertor.UserDtoConvertor;
import com.uncia.blog.entities.User;
import com.uncia.blog.exception.ResourseNotFoundException;
import com.uncia.blog.payloads.UserDto;
import com.uncia.blog.repositories.UserRepo;

//1) add @Service annotation because we can not make  interface as a service class    
//2) implements service interface method
//3) @Autowired repository and DTO class


@Service
public class userServiceImpl implements UserService {

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private UserDtoConvertor userDtoConvertor;

	@Override
	public UserDto createUser(UserDto userDto) {
		User user = this.userDtoConvertor.DtoToUser(userDto);
		User saveUser = this.userRepo.save(user);
		return this.userDtoConvertor.userToDto(saveUser);
	}

	@Override
	public UserDto updateUser(Long id, UserDto userDto) {
		User user = this.userRepo.findById(id).orElseThrow(() -> new ResourseNotFoundException(id, " id ", "User"));
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setAbout(userDto.getAbout());
		User userSaved = this.userRepo.save(user);
		return this.userDtoConvertor.userToDto(userSaved);
	}

	@Override
	public UserDto getUser(Long id) {
		User user = this.userRepo.findById(id).orElseThrow(() -> new ResourseNotFoundException(id, " id ", "User"));
		return this.userDtoConvertor.userToDto(user);
	}

	@Override
	public List<UserDto> getAllUser() {
		List<User> user = this.userRepo.findAll();
		List<UserDto> userDto = user.stream().map(e -> this.userDtoConvertor.userToDto(e)).collect(Collectors.toList());
		return userDto;
	}

	@Override
	public void deleteUser(Long id) {

		User user = this.userRepo.findById(id).orElseThrow(() -> new ResourseNotFoundException(id, " id ", "User"));
		this.userRepo.delete(user);

	}

	@Override
	public void deleteAllUser() {
		this.userRepo.deleteAll();
	}

}
