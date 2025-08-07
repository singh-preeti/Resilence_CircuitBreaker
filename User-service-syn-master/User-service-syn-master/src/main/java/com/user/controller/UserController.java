package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.model.Contact;
import com.user.model.User;
import com.user.service.ContactService;

import com.user.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	

	    @Autowired
	    private ContactService contactService;

	    @GetMapping("/{userId}")
	    public ResponseEntity<User> getUser(@PathVariable("userId") Long userId) {
	        List<Contact> contacts = contactService.getContactsByUserId(userId);
	        User user = new User(userId, "John", "john@example.com", contacts);
	        return ResponseEntity.ok(user);
	    }
	}


