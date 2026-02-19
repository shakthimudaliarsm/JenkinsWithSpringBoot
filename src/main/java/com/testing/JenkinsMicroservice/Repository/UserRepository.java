package com.testing.JenkinsMicroservice.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.testing.JenkinsMicroservice.Entity.User;

@Component
public class UserRepository {
	List<User> listOfUsers = new ArrayList<>();
	
	public List<User> getUsers(){
		return this.listOfUsers;
	}
	
	public void addUsers(User user) {
		this.listOfUsers.add(user);
		System.out.println(listOfUsers.toString());
	}
}
