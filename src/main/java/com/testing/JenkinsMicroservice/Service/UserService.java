package com.testing.JenkinsMicroservice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.testing.JenkinsMicroservice.Entity.User;
import com.testing.JenkinsMicroservice.Repository.UserRepository;
@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	
	public User addUsers(User user) {
		userRepository.addUsers(user);
		return user;
	}
	
	public List<User> getUsers() {
		return userRepository.getUsers();
	}
}
