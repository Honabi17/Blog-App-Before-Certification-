package com.example.demo.mapper;

import com.example.demo.dto.PersonDTO;
import com.example.demo.entity.Person;

public class PersonMapper {

    // ENTITY -> DTO
    public static PersonDTO toDTO(Person person){
        if(person == null){
            return null;
        }

        return new PersonDTO(
                person.getId(),
                person.getFirstName(),
                person.getLastName(),
                person.getEmail(),
                person.getPhone(),
                person.getBirthDay() != null ? person.getBirthDay().toString() : null
        );
    }

    // DTO -> ENTITY
    public static Person toEntity(PersonDTO dto){
        if(dto == null){
            return null;
        }

        Person person = new Person();
        person.setId(dto.id());
        person.setFirstName(dto.firstName());
        person.setLastName(dto.lastName());
        person.setEmail(dto.email());
        person.setPhone(dto.phone());

        if(dto.birthDay() != null){
            person.setBirthDay(java.time.LocalDate.parse(dto.birthDay()));
        }

        return person;
    }
}
