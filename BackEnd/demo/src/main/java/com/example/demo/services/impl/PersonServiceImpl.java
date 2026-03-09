package com.example.demo.services.impl;

import com.example.demo.dto.PersonDTO;
import com.example.demo.entity.Person;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.mapper.PersonMapper;
import com.example.demo.repositories.PersonRepository;
import com.example.demo.services.PersonService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository){

        this.personRepository = personRepository;
    }

    @Override
    public PersonDTO created(PersonDTO dto) {

        Person person = PersonMapper.toEntity(dto);
        Person saved = personRepository.save(person);

        return PersonMapper.toDTO(saved);
    }

    @Override
    public PersonDTO findById(Long id) {

        Person person = personRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Person not found with id:" + id));

        return PersonMapper.toDTO(person);
    }

    @Override
    public List<PersonDTO> findAll() {

        return personRepository.findAll()
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PersonDTO updated(Long id, PersonDTO dto) {

        Person exist = personRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Person not found with id:" + id));

        exist.setFirstName(dto.firstName());
        exist.setLastName(dto.lastName());
        exist.setEmail(dto.email());
        exist.setPhone(dto.phone());

        if(dto.birthDay() != null){
            exist.setBirthDay(java.time.LocalDate.parse(dto.birthDay()));
        }

        Person updated = personRepository.save(exist);

        return PersonMapper.toDTO(updated);
    }

    @Override
    public void deleted(Long id) {

        if(!personRepository.existsById(id)){
            throw new ResourceNotFoundException("Person not found with id:" + id);
        }

        personRepository.deleteById(id);
    }
}
