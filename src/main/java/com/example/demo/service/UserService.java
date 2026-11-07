package com.example.demo.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.domain.User;
import com.example.demo.dto.AddUserRequest;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	private  final UserRepository userRepository ;
	private  final PasswordEncoder passwordEncoder ;
	public Long save(AddUserRequest dto) {
	       return userRepository.save(User.builder()
	               .email(dto.getEmail())
	               .password(passwordEncoder.encode(dto.getPassword()))
	               .build()).getId();
	    }

}
