package com.uncia.blog.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Model class steps :
// 1) Add dependency for model mapper
// 2) add @Configuration model mapper class
// 3) add @bean annotation for modelmapper method
// 4) add return always model mapper


@Configuration
public class UserModelMapper {
	
	@Bean
	public ModelMapper userModelmap () {
		return new ModelMapper();
		
	}

}
