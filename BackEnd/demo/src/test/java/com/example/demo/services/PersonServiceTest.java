package com.example.demo.services;

import com.example.demo.dto.PersonDTO;
import com.example.demo.entity.Person;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.fakes.FakePersonRepository;
import com.example.demo.services.impl.PersonServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class PersonServiceTest {

    private PersonServiceImpl service;
    private FakePersonRepository repository;

    @BeforeEach
    void setup(){
        repository = new FakePersonRepository();
        service = new PersonServiceImpl(repository);
    }

    private Person createAndSavePerson(Long id){
        Person p = new Person(
                id,
                "First" + id,
                "Last" + id,
                "firstLast" + id + "@blog.com",
                "+351912345678",
                LocalDate.of(2000,01,01)
        );

        repository.save(p);
        return p;
    }

    private PersonDTO createPersonDTO(Long id){
        return new PersonDTO(
                id,
                "First" + id,
                "Last" + id,
                "firstLast" + id + "@blog.com",
                "+351912345678",
                "2000-01-01"
        );
    }

    @Test
    void shouldCreatePersonSuccessfully(){
        PersonDTO dto = createPersonDTO(null);
        PersonDTO result = service.created(dto);

        assertNotNull(result.id());
        assertEquals(dto.firstName(), result.firstName());
        assertEquals(dto.email(), result.email());
    }

    @Test
    void shouldFindPersonById(){
        Person save = createAndSavePerson(1L);
        PersonDTO result = service.findById(1L);

        assertEquals(save.getId(), result.id());
        assertEquals(save.getEmail(), result.email());
    }

    @Test
    void shouldThrowWhenPersonNotFound(){
        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void shouldReturnAllPersons(){
        createAndSavePerson(1L);
        createAndSavePerson(2L);

        List<PersonDTO> result = service.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void shouldUpdatePersonSuccessfully(){
        createAndSavePerson(1L);

        PersonDTO dto = new PersonDTO(
                1L,
                "Maria",
                "Update",
                "mariaUpdate@blog.com",
                "+351923456789",
                "2001-01-01"
        );

        PersonDTO result = service.updated(1L, dto);

        assertEquals("Update", result.lastName());
        assertEquals("+351923456789", result.phone());
        assertEquals("2001-01-01", result.birthDay());
        assertEquals("mariaUpdate@blog.com", result.email());
    }

    @Test
    void shouldThrowWhenUpdatingNonExistingPerson(){
        PersonDTO dto = createPersonDTO(1L);

        assertThrows(ResourceNotFoundException.class, () -> service.updated(1L, dto));
    }

    @Test
    void shouldDeletePersonSuccessfully(){
        createAndSavePerson(1L);

        service.deleted(1L);

        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void shouldThrowWhenDeletingNonExistingPerson(){
        assertThrows(ResourceNotFoundException.class, () -> service.deleted(99L));
    }
}
