package com.example.demo.fakes;

import com.example.demo.entity.Category;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.repositories.PostRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import java.util.*;
import java.util.function.Function;

public class FakePostRepository implements PostRepository {

    private final Map<Long, Post> storage = new HashMap<>();

    @Override
    public Optional<Post> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Post save(Post post) {
        if (post.getId() == null) {
            post.setId((long) (storage.size() + 1));
        }
        storage.put(post.getId(), post);
        return post;
    }

    @Override
    public <S extends Post> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public List<Post> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<Post> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    // Métodos não usados no teste podem ficar vazios
    @Override
    public void delete(Post post) {
        storage.remove(post.getId());
    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Post> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

    @Override
    public List<Post> findByAuthorId(Long authorId) {
        return List.of();
    }

    @Override
    public List<Post> findAllByOrderByPublishedAtDesc() {
        return List.of();
    }

    @Override
    public long countByAuthorId(Long AuthorId) {
        return 0;
    }

    @Override
    public long countByAllowedUsersContains(User user) {
        return 0;
    }

    @Override
    public long countByCategoriesContains(Category category) {
        return 0;
    }

    @Override
    public List<Object[]> countByAuthorPerMonth(Long userId) {
        return List.of();
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Post> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Post> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Post> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Post getOne(Long aLong) {
        return null;
    }

    @Override
    public Post getById(Long aLong) {
        return null;
    }

    @Override
    public Post getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Post> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Post> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Post> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Post> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Post> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Post> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Post, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public List<Post> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Post> findAll(Pageable pageable) {
        return null;
    }
}

