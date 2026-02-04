package br.com.starling.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import br.com.starling.model.Person;

@Service
public class PersonService {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonService.class.getName());

    public Person getById(String id) {
        logger.info("Getting person by id: " + id);
        return this.mockNewPerson();
    }

    public List<Person> getAll() {
        logger.info("Getting all persons");
        List<Person> persons = new ArrayList<Person>();

        for (int i = 0; i < 10; i++) {
            persons.add(this.mockNewPerson());
        }

        return persons;
    }

    private Person mockNewPerson() {
        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setName("name");
        person.setLastName("lastName");
        person.setAddress("address");
        person.setGender("gender");
        return person;
    }
}
