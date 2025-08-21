package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactController {

    @Autowired
    ContactService service;

    @GetMapping("/")
    public String index(Model model) {
        List<Contact> contacts = service.getAllContactService();
        model.addAttribute("contacts", contacts);
        return "index";
    }

    @GetMapping("/addContact")
    public String showForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "addContact";
    }

    @PostMapping("/addContact")
    public String submitContact(@ModelAttribute Contact contact) {
        service.addContactService(contact);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteContact(@PathVariable("id") long id) {
        service.deleteContactService(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editContact(@PathVariable("id") long id, Model model) {
        Contact editcontact = service.editContactService(id);
        model.addAttribute("contact", editcontact);
        return "editForm";
    }
}
