package com.uncia.blog.DtoConvertor;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.uncia.blog.config.UserModelMapper;
import com.uncia.blog.entities.User;
import com.uncia.blog.payloads.UserDto;

// 1) Add  @Component validation to Automatic Detection model mapper bean class
// 2) create ModelMapper class reference avriable with help of @Autowired
// 3) Dto Convertor  create reference variable for model mapper config class
// 4) call model mapper class method using model mapper reference variable
// 5)call map method to pass value in key and value form  first pass object class variable then Converting class name with .class extension


@Component
public class UserDtoConvertor {
	
	@Autowired
	private UserModelMapper modelmap ;
	
	
	public UserDto userToDto(User user) {
	UserDto userDto =	this.modelmap.userModelmap().map(user, UserDto.class);
		return userDto;
	}
	
	public User DtoToUser (UserDto userDto) {
		User user = this.modelmap.userModelmap().map(userDto, User.class);
		return user;
	}
	
	public List<UserDto> userToDtoList(List<User> user) {
	List<UserDto> userDto = user.stream().map(e -> userToDto(e)).collect(Collectors.toList());
		return userDto;
	}
	
	public List <User> DtoToUser (List<UserDto> userDto) {
		List<User> user = userDto.stream().map(e -> DtoToUser(e)).collect(Collectors.toList());
		return user;
	}
	

}
