package br.com.starling.mapper;

import java.util.ArrayList;
import java.util.List;

import br.com.starling.DTO.person.PersonDto;
import br.com.starling.model.Person;

public class PersonMapper {

    public static Person toEntity(PersonDto personDTO) {
        Person person = new Person();

        person.setId(personDTO.getId());
        person.setName(personDTO.getName());
        person.setLastName(personDTO.getLastName());
        person.setAddress(personDTO.getAddress());
        person.setGender(personDTO.getGender());

        return person;
    }

    public static PersonDto toDTO(Person person) {
        PersonDto personDTO = new PersonDto(
            person.getId(),
            person.getName(),
            person.getLastName(),
            person.getAddress(),
            person.getGender()
        );

        return personDTO;
    }

    public static List<PersonDto> toDTOs(List<Person> persons) {
        List<PersonDto> personDTOs = new ArrayList<PersonDto>();
        for (Person person : persons) {
            personDTOs.add(toDTO(person));
        }
        return personDTOs;
    }
}
