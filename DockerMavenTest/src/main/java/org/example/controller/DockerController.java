package org.example.controller;

import lombok.RequiredArgsConstructor;

import org.example.model.Person;
import org.example.repository.Repository;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RequestMapping("/person")
@RestController
@RequiredArgsConstructor
public class DockerController {

    private final Repository repo;

    @GetMapping
    public List<Person> getAll() {
        return repo.findAll();
    }

    @GetMapping("/example")
    public String getExample() {
        return "Hello from first service";
    }

    @PostMapping
    public Person add(@RequestBody Person person) {
        return repo.save(person);
    }

}
