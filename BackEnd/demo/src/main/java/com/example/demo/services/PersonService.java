package com.example.demo.services;

import com.example.demo.dto.PersonDTO;

import java.util.List;

public interface PersonService {

    PersonDTO created(PersonDTO dto);

    PersonDTO findById(Long id);
    List<PersonDTO> findAll();

    PersonDTO updated(Long id, PersonDTO dto);

    void deleted(Long id);
}
