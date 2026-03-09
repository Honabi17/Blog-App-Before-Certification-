package com.example.demo.controllers;

import com.example.demo.dto.PersonDTO;
import com.example.demo.services.PersonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService){

        this.personService = personService;
    }

    @PostMapping
    public ResponseEntity<PersonDTO> created(@Valid @RequestBody PersonDTO dto){

        PersonDTO created = personService.created(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDTO> findById(@PathVariable Long id){

        PersonDTO person = personService.findById(id);

        return ResponseEntity.ok(person);

    }

    @GetMapping
    public ResponseEntity<List<PersonDTO>> findAll(){

        List<PersonDTO> persons = personService.findAll();

        return ResponseEntity.ok(persons);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonDTO> updated(@PathVariable Long id, @Valid @RequestBody PersonDTO dto){

        PersonDTO update = personService.updated(id, dto);

        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PersonDTO> deleted(@PathVariable Long id){

        personService.deleted(id);

        return ResponseEntity.noContent().build();
    }
}
