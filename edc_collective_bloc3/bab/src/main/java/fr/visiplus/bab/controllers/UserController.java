package fr.visiplus.bab.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;


import fr.visiplus.bab.dtos.LoginRequest;
import fr.visiplus.bab.dtos.UserDTO;
import fr.visiplus.bab.services.UserService;

@RestController
public class UserController {
	
	private UserService userService;
	
	public UserController(final UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/login")
	public ResponseEntity<UserDTO> login(@RequestBody LoginRequest login) {
		return ResponseEntity.of(userService.login(login));		
	}

	// Nouvelle route pour permettre l'inscription d'un nouvel utilisateur
	@PostMapping("/register")
	public ResponseEntity<UserDTO> register(@RequestBody LoginRequest login) {
		return userService.register(login)
				.map(userDTO -> ResponseEntity.status(HttpStatus.CREATED).body(userDTO))
				.orElseGet(() -> ResponseEntity.status(HttpStatus.CONFLICT).build());
	}

}
