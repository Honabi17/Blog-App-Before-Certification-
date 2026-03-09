package com.example.demo.fakes;

import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import com.example.demo.repositories.CategoryRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import java.util.*;
import java.util.function.Function;

public class FakeCategoryRepository implements CategoryRepository {

    private final Map<Long, Category> db = new HashMap<>();

    private long idCounter = 1; public boolean existsByName(String name){
        return db.values()
                .stream()
                .anyMatch(c -> c.getName().equals(name));
    }

    @Override
    public List<Category> findByOwnerId(Long ownerId) {
        return List.of();
    }

    @Override
    public long countByOwnerId(Long ownerId) {
        return 0;
    }

    @Override
    public long countByAllowedUsersContains(User user) {
        return 0;
    }

    @Override
    public List<Object[]> countByOwnerPerMonth(Long userId) {
        return List.of();
    }


    public Category save(Category category){

        category.setId(idCounter++);
        db.put(category.getId(), category);
        return category;
    }

    @Override
    public List<Category> findAllById(Iterable<Long> ids) {

        List<Category> result = new ArrayList<>();
        for(Long id :ids){
            if(db.containsKey(id)){
                result.add(db.get(id));
            }
        }

        return result;
    }


    public Optional<Category> findById(Long id){
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public <S extends Category> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    public List<Category> findAll(){
        return new ArrayList<>(db.values());
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(Category entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Category> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Category> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Category> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Category> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Category getOne(Long aLong) {
        return null;
    }

    @Override
    public Category getById(Long aLong) {
        return null;
    }

    @Override
    public Category getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Category> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Category> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Category> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Category> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Category> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Category> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Category, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public List<Category> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Category> findAll(Pageable pageable) {
        return null;
    }
}






