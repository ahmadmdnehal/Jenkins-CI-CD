package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "STUDENTS")
public class Student {
    
    @Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_STUDENTS")
	@SequenceGenerator(name = "SEQ_STUDENTS", sequenceName = "SEQ_STUDENTS", allocationSize = 1)
	@Column(name = "ID", unique = true)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
