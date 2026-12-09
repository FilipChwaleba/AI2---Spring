package com.example.demo;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

@Service
//@SessionScope 
public class PersonService {

    private final List<Person> people = new ArrayList<>();
    public List<Person> getPeople() {
        return people;
    }
    public Person getPerson(int index) {
        return people.get(index);
    }
    public void addPerson(Person person) {
        people.add(person);
    }
    public void setPerson(int index, Person person) {
        people.set(index, person);
    }
    public void removePerson(int index) {
        people.remove(index);
    }
     @PostConstruct
    public void init() {
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Testowa"));
    }
}



