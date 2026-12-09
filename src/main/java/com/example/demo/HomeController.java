package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    private final PersonService personService;

    public HomeController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/people";
    }

    @GetMapping("/people")
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    @GetMapping("/people/{index}")
    public String showPerson(@PathVariable("index") int index, Model model) {
        try {
            Person person = personService.getPerson(index);
            model.addAttribute("person", person);
            return "person";
        } catch (IndexOutOfBoundsException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found", ex);
        }
    }
    @GetMapping("/people/new")
    public String showPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/people")
        public String addPerson(@ModelAttribute("person") Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }

    
}