package br.com.starling.unite.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.starling.DTO.person.PersonDto;
import br.com.starling.mapper.PersonMapper;
import br.com.starling.model.Person;

@SpringBootTest
class PersonMapperTests {

    @Test
    void shouldConvertEntityToDTO() {
        Person person = new Person();
        person.setId(1L);
        person.setName("John");
        person.setLastName("Doe");
        person.setAddress("123 Main St");
        person.setGender("Male");

        PersonDto personDTO = PersonMapper.toDTO(person);
        assertEquals(person.getId(), personDTO.getId());
        assertEquals(person.getName(), personDTO.getName());
        assertEquals(person.getLastName(), personDTO.getLastName());
        assertEquals(person.getAddress(), personDTO.getAddress());
        assertEquals(person.getGender(), personDTO.getGender());
        assertNotNull(personDTO);

        Person person2 = new Person();
        person.setName("John");
        person.setLastName("Doe");
        person.setAddress("123 Main St");
        person.setGender("Male");

        PersonDto personDTO2 = PersonMapper.toDTO(person2);
        assertEquals(person2.getId(), personDTO2.getId());
        assertEquals(person2.getName(), personDTO2.getName());
        assertEquals(person2.getLastName(), personDTO2.getLastName());
        assertEquals(person2.getAddress(), personDTO2.getAddress());
        assertEquals(person2.getGender(), personDTO2.getGender());
        assertNotNull(personDTO2);
    }

    @Test
    void shouldConvertDTOtoEntity() {
        PersonDto personDTO = new PersonDto(
            1L,
            "John",
            "Doe",
            "123 Main St",
            "Male"
        );

        Person person = PersonMapper.toEntity(personDTO);
        assertEquals(personDTO.getId(), person.getId());
        assertEquals(personDTO.getName(), person.getName());
        assertEquals(personDTO.getLastName(), person.getLastName());
        assertEquals(personDTO.getAddress(), person.getAddress());
        assertEquals(personDTO.getGender(), person.getGender());
        assertNotNull(person);

        PersonDto personDTO2 = new PersonDto(
            null,
            "John",
            "Doe",
            "123 Main St",
            "Male"
        );

        Person person2 = PersonMapper.toEntity(personDTO2);
        assertEquals(personDTO2.getId(), person2.getId());
        assertEquals(personDTO2.getName(), person2.getName());
        assertEquals(personDTO2.getLastName(), person2.getLastName());
        assertEquals(personDTO2.getAddress(), person2.getAddress());
        assertEquals(personDTO2.getGender(), person2.getGender());
        assertNotNull(person2);
    }

    @Test
    void shouldConvertEntityToDTOList() {
        Person person = new Person();
        person.setId(1L);
        person.setName("John");
        person.setLastName("Doe");
        person.setAddress("123 Main St");
        person.setGender("Male");

        Person person2 = new Person();
        person2.setId(2L);
        person2.setName("Jane");
        person2.setLastName("Doe");
        person2.setAddress("456 Elm St");
        person2.setGender("Female");

        List<Person> persons = new ArrayList<Person>();
        persons.add(person);
        persons.add(person2);

        List<PersonDto> personDTOs = PersonMapper.toDTOs(persons);
        assertEquals(persons.size(), personDTOs.size());
        assertEquals(persons.getFirst().getId(), personDTOs.getFirst().getId());
        assertEquals(persons.getLast().getId(), personDTOs.getLast().getId());
        assertNotNull(personDTOs);
    }
}
