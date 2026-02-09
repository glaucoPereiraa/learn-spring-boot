package br.com.starling.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.starling.exception.ResourceNotFoundException;
import br.com.starling.model.Person;
import br.com.starling.services.PersonService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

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

        return personService.getById(Long.parseLong(id))
            .orElseThrow( () -> new ResourceNotFoundException("Person not found") );
    }

    @GetMapping(
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public List<Person> getAll() {
        return personService.getAll();
    }

    @PostMapping(
        produces = MediaType.APPLICATION_JSON_VALUE,
        consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Person create(@RequestBody Person entity) {
        return personService.save(entity);
    }

    @PutMapping(
        path = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE,
        consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Person updated(@PathVariable String id, @RequestBody Person entity) {
        return this.personService.update(Long.parseLong(id), entity)
            .orElseThrow( () -> new ResourceNotFoundException("Person not found") );
    }

    @DeleteMapping(
        path = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public void delete(@PathVariable String id) {
        this.personService.delete(Long.parseLong(id));
    }
}