
package com.alpha.customerService.dto;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerDTO {
	@NotBlank(message = "Name is required")
	@Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
	private String name;
	@Length(min=10,max=10, message="phone no must be of size 10")
	private long phone;
	@NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address with the length 70")
	private String mail;
	@Size(min=18,max=70,message="the age should be greater than 18 and less than 70")
	private int age;

	private String gender;

	// No-argument constructor
	public CustomerDTO() {
	}

	// Parameterized constructor
	public CustomerDTO(String name, long phone, String mail, int age, String gender) {
		this.name = name;
		this.phone = phone;
		this.mail = mail;
		this.age = age;
		this.gender = gender;
	}

	// Getters and Setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}
}
