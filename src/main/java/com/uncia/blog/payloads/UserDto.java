package com.uncia.blog.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// no args
// all agrgs
// getter and setter

//Steps :
//1. add dependency - > spring-boot-starter-validation
//2. add @valid annotation in controller class before request body and object of controller api where we pass
//3. user validation on return data class like Dto or entity etc
//4. user the Hibernet field validation



public class UserDto {
	
	@NotEmpty
	@Size(min =3,message = "User name should be more tha # charecter !!")
	private String name;
	
	@Email ( message = "Invalid email format")
	private String email;
	
	@NotEmpty
	@Pattern(regexp = "^[a-zA-Z0-9]{8,}$",message = "Password must be at least 8 characters long and contain only letters and digits")
	private String password;
	
	@NotNull
	private String about;
	
	public UserDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserDto(String name, String email, String password, String about) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.about = about;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}


}
