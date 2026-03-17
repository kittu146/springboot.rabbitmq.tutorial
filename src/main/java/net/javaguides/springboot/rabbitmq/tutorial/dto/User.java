package net.javaguides.springboot.rabbitmq.tutorial.dto;

import java.io.Serializable;

import lombok.Data;

@Data
public class User  {

	public User() {
	}
	private int id;
	private String firstName;
	private String lastName;
	
}
