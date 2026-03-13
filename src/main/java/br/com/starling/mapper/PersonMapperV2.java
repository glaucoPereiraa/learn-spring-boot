package br.com.starling.mapper;

import java.util.ArrayList;
import java.util.List;

import br.com.starling.DTO.person.PersonDtoV2;
import br.com.starling.model.Person;

public class PersonMapperV2 {

    public static Person toEntity(PersonDtoV2 personDTO) {
        Person person = new Person();

        person.setId(personDTO.getId());
        person.setName(personDTO.getName());
        person.setLastName(personDTO.getLastName());
        person.setAddress(personDTO.getAddress());
        person.setGender(personDTO.getGender());
        person.setBirthDay(personDTO.getBirthDay());

        return person;
    }

    public static PersonDtoV2 toDTO(Person person) {
        PersonDtoV2 personDTO = new PersonDtoV2(
            person.getId(),
            person.getName(),
            person.getLastName(),
            person.getAddress(),
            person.getGender(),
            person.getBirthDay()
        );

        return personDTO;
    }

    public static List<PersonDtoV2> toDTOs(List<Person> persons) {
        List<PersonDtoV2> personDTOs = new ArrayList<PersonDtoV2>();
        for (Person person : persons) {
            personDTOs.add(toDTO(person));
        }
        return personDTOs;
    }
}
