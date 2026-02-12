package com.example.demo.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;

public interface AuthenticationRepositry extends JpaRepository<User, Integer> {
	
	Optional<User> findByName(String name);
	
}
