package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repo;

    public List<Contact> getAllContactService() {
        return repo.findAll();
    }

    public Contact addContactService(Contact contact) {
        return repo.save(contact);
    }

    public void deleteContactService(long id) {
        repo.deleteById(id);
    }

    public Contact editContactService(long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Contact not found with id " + id));
    }
}
