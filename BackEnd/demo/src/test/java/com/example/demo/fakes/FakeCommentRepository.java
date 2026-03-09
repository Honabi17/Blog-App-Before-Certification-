package com.example.demo.fakes;

import com.example.demo.entity.Comment;
import com.example.demo.repositories.CommentRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.*;
import java.util.function.Function;

public class FakeCommentRepository implements CommentRepository {

    private final Map<Long, Comment> db = new HashMap<>();
    private long idCounter = 1L;

    @Override
    public Comment save(Comment comment){
        if(comment.getId() == null){
            comment.setId(idCounter++);
        }

        db.put(comment.getId(), comment);
        return comment;
    }

    @Override
    public Optional<Comment> findById(Long id){
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public <S extends Comment> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public List<Comment> findAll(){
        return new ArrayList<>(db.values());
    }

    @Override
    public List<Comment> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(Comment comment){
        db.remove(comment.getId());
    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Comment> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Comment> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Comment> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Comment> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Comment getOne(Long aLong) {
        return null;
    }

    @Override
    public Comment getById(Long aLong) {
        return null;
    }

    @Override
    public Comment getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Comment> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Comment> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Comment> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Comment> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Comment> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Comment> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Comment, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public List<Comment> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Comment> findAll(Pageable pageable) {
        return null;
    }

    @Override
    public List<Comment> findByPostIdOrderByCommentedAtAsc(Long postId) {
        return List.of();
    }

    @Override
    public long countByAuthorId(Long authorId) {
        return 0;
    }


