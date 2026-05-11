package com.ProjectAadhar.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users") 

public class User {
	
	@Id
	
	private String name;
	private int age;
	private Long aadhar;
	private double balance;
	
	
	public User() {
	
	}
	public User(String name, int age, Long aadhar, double balance) {
		super();                             // Parameterized constructor
		this.name = name;
		this.age = age;
		this.aadhar = aadhar;
		balance = balance;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		balance = balance;
	}
	public Long getAadhar() {
		return aadhar;
	}
	public void setAadhar(Long aadhar) {
		this.aadhar = aadhar;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String toString() {
		return "User{name=" + name + ", age=" + age + "}";
}
}
