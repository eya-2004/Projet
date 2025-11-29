package com.example.demo;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity

public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	private String username; 
	private String pd;
	
	public User() {} 
public  User(String username,String pd) {
	this.username=username;
	this.pd=pd;
}
public long getId() {
	return id;
}
public void setId(long id) {
	this.id=id;
}
public String getUsername() {
	return username;
	
}
public void setUsername(String username) {
	this.username=username;
}
public String getPd() {
	return pd;
}
public void setPd(String pd) {
	this.pd=pd;
}

}
