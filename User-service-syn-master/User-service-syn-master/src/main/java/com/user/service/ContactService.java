package com.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.model.Contact;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ContactService {

    @Autowired
    private ContactClient contactClient;

    @CircuitBreaker(name = "contactService", fallbackMethod = "getContactsFallback")
    public List<Contact> getContactsByUserId(Long userId) {
        return contactClient.getContacts(userId);
    }

    // Fallback method: must match parameters + Throwable at the end
    public List<Contact> getContactsFallback(Long userId, Throwable throwable) {
        return List.of(new Contact(0L, "Fallback contact", "0000000000",101L));
    }
//      public String getContactsFallback() {
//    	  return "Contact Service is Down";
//      }
}
