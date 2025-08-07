package com.user.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import com.user.model.Contact;
@FeignClient(name = "contact-service", url = "http://localhost:9002")
public interface ContactClient {

    @GetMapping("/contact/user/{userId}")
    List<Contact> getContacts(@PathVariable("userId") Long userId);
}
