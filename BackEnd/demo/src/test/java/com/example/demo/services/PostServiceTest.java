package com.example.demo.services;

import com.example.demo.dto.PostDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.fakes.FakeCategoryRepository;
import com.example.demo.fakes.FakePostRepository;
import com.example.demo.fakes.FakeUserRepository;
import com.example.demo.services.impl.PostServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;


public class PostServiceTest {

    private PostServiceImpl service;
    private FakePostRepository postRepository;
    private FakeUserRepository userRepository;
    private FakeCategoryRepository categoryRepository;

    @BeforeEach
    void setup() {
        postRepository = new FakePostRepository();
        userRepository = new FakeUserRepository();
        categoryRepository = new FakeCategoryRepository();

        service = new PostServiceImpl(postRepository, userRepository, categoryRepository);
    }

    private User createUser(String username){
        User u = new User();
        u.setUsername(username);

        return userRepository.save(u);
    }

    private Category createCategory(String name){
        Category c = new Category();
        c.setName(name);

        return categoryRepository.save(c);
    }

    private Post createPost(User u, Category c){
        Post p = new Post();
        p.setTitle("Default");
        p.setContent("Default");
        p.setAuthor(u);
        p.setCategories(List.of(c));

        return postRepository.save(p);
    }

    private PostDTO createPostDTO(User u, Category c){
        return new PostDTO(
                null,
                "Title",
                "Content",
                u.getId(),
                List.of(c.getId())
        );
    }

    @Test
    void shouldCreatePost() {
        User user = createUser("John");
        Category category = createCategory("Tech");
        PostDTO dto = createPostDTO(user , category);

        PostDTO result = service.created(dto);

        Assertions.assertNotNull(result.id());
        Assertions.assertEquals("Title", result.title());
    }

    @Test
    void shouldThrowWhenAuthorNotFound(){
        Category category = createCategory("Tech");

        PostDTO dto = new PostDTO(
                null,
                "Title",
                "Content",
                999L,
                List.of(category.getId())
        );

        Assertions.assertThrows(ResourceNotFoundException.class, () -> {
            service.created(dto);
        });
    }

    @Test
    void shouldThrowWhenCategoriesNotFound(){

        User user = createUser("John");

        PostDTO dto = new PostDTO(
                null,
                "Title",
                "Content",
                user.getId(),
                List.of(999L)
        );

        Assertions.assertThrows(
                ResourceNotFoundException.class, () -> {
                    service.created(dto);
        });
    }

    @Test
    void shouldFindPostById(){
        User user = createUser("John");
        Category category = createCategory("Tech");
        Post post = createPost(user, category);

        PostDTO found = service.findById(post.getId());

        Assertions.assertEquals(post.getId(), found.id());
    }

    @Test
    void shouldThrowWhenPostNotFound(){
        Assertions.assertThrows(ResourceNotFoundException.class, () ->{
            service.findById(999L);
        });
    }

    @Test
    void shouldUpdatePost(){
        User user = createUser("John");
        Category category = createCategory("Tech");
        Post post = createPost(user, category);

        PostDTO dto = new PostDTO(
                null,
                "New title",
                "New content",
                user.getId(),
                List.of(category.getId())
        );

        PostDTO updated = service.updated(post.getId(), dto);

        Assertions.assertEquals("New title", updated.title());
    }

    @Test
    void shouldDeletePost(){
        User user = createUser("John");
        Category category = createCategory("Tech");
        Post post = createPost(user, category);

        service.deleted(post.getId());

        Assertions.assertFalse(postRepository.existsById(post.getId()));
    }

    @Test
    void shouldThrowWhenDeletingNonExistingPost(){
        Assertions.assertThrows(ResourceNotFoundException.class, () -> {
            service.deleted(999L);
        });
    }

}