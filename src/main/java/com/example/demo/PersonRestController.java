package com.example.demo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    @ExceptionHandler(IndexOutOfBoundsException.class)
    public ResponseEntity<Void> missingPerson() {
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    @GetMapping("/{index}")
    public Person getPerson(@PathVariable("index") int index) {

    System.out.println("GET request received");
    System.out.println("Requested index: " + index);
    System.out.println("List size: " + personService.getPeople().size());

    return personService.getPerson(index);
    }

    @PostMapping
    public ResponseEntity<Void> addPerson(
        @RequestBody Person person) {

    personService.addPerson(person);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .build();
    }

    @PutMapping("/{index}")
    public ResponseEntity<Void> updatePerson(
        @PathVariable("index") int index,
        @RequestBody Person person) {

    personService.setPerson(index, person);

    return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> removePerson(
        @PathVariable("index") int index) {

    personService.removePerson(index);

    return ResponseEntity.noContent().build();
    }

}