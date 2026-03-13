package br.com.starling.services;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import br.com.starling.DTO.person.PersonDto;
import br.com.starling.DTO.person.PersonDtoV2;
import br.com.starling.mapper.PersonMapper;
import br.com.starling.mapper.PersonMapperV2;
import br.com.starling.model.Person;
import br.com.starling.repository.PersonRepositoryInterface;

@Service
public class PersonService {
    private Logger logger = Logger.getLogger(PersonService.class.getName());

    @Autowired
    PersonRepositoryInterface personRepository;

    public Optional<PersonDto> getById(Long id) {
        logger.info("Getting person by id: " + id);

        if (id == null) {
            return Optional.empty();
        }

        Optional<Person> person = this.personRepository.findById(id);

        if (person.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(PersonMapper.toDTO(person.get()));
    }

    public List<PersonDto> getAll() {
        logger.info("Getting all persons");

        List<Person> persons = this.personRepository.findAll();

        return PersonMapper.toDTOs(persons);
    }

    public PersonDto save(PersonDto person) {
        logger.info("Saving person: " + person);

        Person personEntity = this.personRepository.save(PersonMapper.toEntity(person));

        return PersonMapper.toDTO(personEntity);
    }

    public PersonDtoV2 saveV2(PersonDtoV2 person) {
        logger.info("Saving person v2: " + person);

        Person personEntity = this.personRepository.save(PersonMapperV2.toEntity(person));

        return PersonMapperV2.toDTO(personEntity);
    }

    public Optional<PersonDto> update(Long id, PersonDto person) {
        logger.info("Updating person: " + person);

        Optional<Person> optionalPerson = this.personRepository.findById(id);

        if (optionalPerson.isPresent()) {
            Person personUpdate = optionalPerson.get();
            personUpdate.setId(personUpdate.getId());
            personUpdate.setName(person.getName());
            personUpdate.setLastName(person.getLastName());
            personUpdate.setAddress(person.getAddress());
            personUpdate.setGender(person.getGender());

            return Optional.of(PersonMapper.toDTO(this.personRepository.save(personUpdate)));
        }

        return Optional.empty();
    }

    public ResponseEntity<?> delete(Long id) {
        logger.info("Deleting person by id: " + id);
        this.personRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
