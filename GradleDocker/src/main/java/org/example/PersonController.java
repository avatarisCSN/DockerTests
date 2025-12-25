package org.example;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PersonController {

    private final PersonRepository repository;

    @GetMapping("/users")
    public List<Person> getAll() {
        return repository.findAll();
    }

    @PostMapping("/users")
    public Person create(@RequestBody Person person) {
        return repository.save(person);
    }
}