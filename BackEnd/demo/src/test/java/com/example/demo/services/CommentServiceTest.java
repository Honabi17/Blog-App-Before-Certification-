package com.example.demo.services;

import com.example.demo.dto.CommentDTO;
import com.example.demo.entity.Comment;
import com.example.demo.entity.Person;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.Role;
import org.springframework.security.access.AccessDeniedException;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.fakes.FakeCommentRepository;
import com.example.demo.fakes.FakePostRepository;
import com.example.demo.fakes.FakeUserRepository;
import com.example.demo.services.impl.CommentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class CommentServiceTest {

    private CommentServiceImpl service;
    private FakeCommentRepository commentRepository;
    private FakeUserRepository userRepository;
    private FakePostRepository postRepository;

    @BeforeEach
    void setup() {
        commentRepository = new FakeCommentRepository();
        userRepository = new FakeUserRepository();
        postRepository = new FakePostRepository();

        service = new CommentServiceImpl(commentRepository, userRepository, postRepository);

        mockAuthenticatedUser(1L, "John");
    }

    private void mockAuthenticatedUser(Long id, String username) {
        User user = new User();
        user.setId(id);
        user.setUsername(username);
        user.setRole(Role.USER);

        userRepository.save(user);

        Authentication auth = Mockito.mock(Authentication.class);
        Mockito.when(auth.getName()).thenReturn(username);

        SecurityContext context = Mockito.mock(SecurityContext.class);
        Mockito.when(context.getAuthentication()).thenReturn(auth);

        SecurityContextHolder.setContext(context);
    }

    private Person createPerson(Long id) {
        return new Person(
                id,
                "Name " + id,
                "Last" + id,
                "email" + id + "@blog.com",
                "+351934567891",
                LocalDateTime.now().toLocalDate()
        );
    }

    private User createAndSaveUser(Long id, String username) {
        Person person = createPerson(id);
        User user = new User(id, username, "123", person);
        user.setRole(Role.USER);
        userRepository.save(user);
        return user;
    }

    private Post createAndSavePost(Long id, User author) {
        Post post = new Post(id, "Title " + id, "Content " + id, author, new java.util.ArrayList<>());
        postRepository.save(post);
        return post;
    }

    private Comment createAndSaveComment(Long id, String content, User author, Post post) {
        Comment comment = new Comment(id, content, LocalDateTime.now(), author, post);
        commentRepository.save(comment);
        return comment;
    }

    private CommentDTO createCommentDTO(Long postId, String content) {
        return new CommentDTO(
                null,
                content,
                postId
        );
    }

    @Test
    void shouldCreateCommentSuccessfully() {
        User author = userRepository.findById(1L).get();
        Post post = createAndSavePost(1L, author);

        CommentDTO dto = createCommentDTO(post.getId(), "Nice post!");

        CommentDTO result = service.created(dto);

        assertEquals("Nice post!", result.content());
        assertEquals(post.getId(), result.postId());
    }

    @Test
    void shouldThrowWhenPostDoesNotExist() {
        CommentDTO dto = createCommentDTO(999L, "Nice post!");

        assertThrows(ResourceNotFoundException.class, () -> service.created(dto));
    }

    @Test
    void shouldDeleteCommentWhenOwner() {
        User author = userRepository.findById(1L).get();
        Post post = createAndSavePost(1L, author);
        createAndSaveComment(1L, "Content", author, post);

        service.deleted(1L);

        assertTrue(commentRepository.findAll().isEmpty());
    }

    @Test
    void shouldThrowWhenRequesterIsNotOwner() {
        User author = userRepository.findById(1L).get();
        User other = createAndSaveUser(2L, "Maria");

        Post post = createAndSavePost(1L, author);
        createAndSaveComment(1L, "Content", author, post);

        mockAuthenticatedUser(2L, "Maria");

        assertThrows(AccessDeniedException.class, () -> service.deleted(1L));
    }
}


