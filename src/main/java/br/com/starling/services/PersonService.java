package br.com.starling.services;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.starling.model.Person;
import br.com.starling.repository.PersonRepositoryInterface;

@Service
public class PersonService {
    private Logger logger = Logger.getLogger(PersonService.class.getName());

    @Autowired
    PersonRepositoryInterface personRepository;

    public Optional<Person> getById(Long id) {
        logger.info("Getting person by id: " + id);
        return this.personRepository.findById(id);
    }

    public List<Person> getAll() {
        logger.info("Getting all persons");
        return this.personRepository.findAll();
    }

    public Person save(Person person) {
        logger.info("Saving person: " + person);
        return this.personRepository.save(person);
    }

    public Optional<Person> update(Long id, Person person) {
        logger.info("Updating person: " + person);

        Optional<Person> optionalPerson = this.personRepository.findById(id);

        if (optionalPerson.isPresent()) {
            person.setId(id);

            return Optional.of(this.personRepository.save(person));
        }

        return Optional.empty();
    }

    public void delete(Long id) {
        logger.info("Deleting person by id: " + id);
        this.personRepository.deleteById(id);
    }
}
