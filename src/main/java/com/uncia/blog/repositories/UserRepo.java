package com.uncia.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uncia.blog.entities.User;


/*
 * PURPOSE:
 * --------
 * Abstraction layer that handles data access and perform operations between the application and the database.
 *   
 * STEPS TO CREATE ENTITY CLASS:
 * -----------------------------
 * 1) make a class as Interface
 * 2) add @Repository
 * 3) extends JPA JpaRepository
 * 4) You can use query also with the help of @query annotation
 */

@Repository
public interface UserRepo extends JpaRepository<User, Long>{

}
