package com.uncia.blog.entities;

// Importing JPA and Lombok annotations for ORM mapping and boilerplate code reduction
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * PURPOSE:
 * --------
 * This class is a JPA Entity that maps to the "Users" table in the database.
 * The purpose of an entity is to represent a table in the database as a Java class, allowing object-relational mapping (ORM).

 * WHY THIS CLASS EXISTS:
 * ----------------------
 * - To allow Spring Data JPA to automatically handle database operations
 *   using this class (like save, find, delete).
 *   
 * STEPS TO CREATE ENTITY CLASS:
 * -----------------------------
 * 1) Use @Entity on the class to mark it as a JPA entity.
 * 2) Add Lombok annotations: @NoArgsConstructor, @AllArgsConstructor, @Getter, @Setter, and @ToString 
 *    to automatically generate constructors, getters, setters, and a toString method.
 * 3) Use @Id and @GeneratedValue(strategy = GenerationType.IDENTITY) on the `id` field 
 *    to mark it as the primary key with auto-increment behavior.
 * 4) Use @Table and @Column annotations to define the table name and column names 
 *    in the database according to your desired naming conventions.
 * 5) add Lombok dependency 
 */


@Entity
@Table(name = "Users")
//Lombok annotations to auto-generate constructors, getters, setters, and toString method
@NoArgsConstructor 
@AllArgsConstructor
@ToString 
@Getter 
@Setter 
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "User_Name")
    private String name;
    @Column(name = "User_email")
    private String email;
    @Column(name = "User_password")
    private String password;
    @Column(name = "User_about")
    private String about;
}
