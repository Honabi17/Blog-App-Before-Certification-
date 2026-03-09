package com.example.demo.fakes;

import com.example.demo.entity.Person;
import com.example.demo.repositories.PersonRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.*;
import java.util.function.Function;

public class FakePersonRepository implements PersonRepository {

    private final Map<Long, Person> db = new HashMap<>();
    private long idCounter = 1L;

    @Override
    public Person save(Person person){
        if(person.getId() == null){
            person.setId(idCounter++);
        }

        db.put(person.getId(), person);
        return person;
    }

    @Override
    public Optional<Person> findById(Long id){
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public boolean existsById(Long id){
        return  db.containsKey(id);
    }

    @Override
    public <S extends Person> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public List<Person> findAll(){
        return new ArrayList<>(db.values());
    }

    @Override
    public List<Person> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long id){
        db.remove(id);
    }

    @Override
    public void delete(Person entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Person> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Person> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Person> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Person> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Person getOne(Long aLong) {
        return null;
    }

    @Override
    public Person getById(Long aLong) {
        return null;
    }

    @Override
    public Person getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Person> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Person> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Person> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Person> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Person> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Person> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Person, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public List<Person> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Person> findAll(Pageable pageable) {
        return null;
    }
}
