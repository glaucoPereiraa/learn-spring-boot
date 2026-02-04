package br.com.starling.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.starling.model.Person;
import br.com.starling.services.PersonService;

@RestController
@RequestMapping("/person")
class PersonController {

    @Autowired
    private PersonService personService;

    @GetMapping(
        path = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Person getById(@PathVariable String id) {
        return personService.getById(id);
    }

    @GetMapping(
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public List<Person> getAll() {
        return personService.getAll();
    }
}