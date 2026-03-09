package com.example.demo.services.impl;

import com.example.demo.dto.PostDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.exceptions.UnauthorizedException;
import com.example.demo.mapper.PostMapper;
import com.example.demo.repositories.CategoryRepository;
import com.example.demo.repositories.PostRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.PostService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public PostServiceImpl(
            PostRepository postRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository
    ){
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    private User getAuthenticatedUser(){
        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new UnauthorizedException("User not authenticated"));
    }

    @Override
    public PostDTO created(PostDTO dto) {

        User author = getAuthenticatedUser();

        List<Category> categories = categoryRepository.findAllById(dto.categoryIds());
        if(categories.isEmpty()) {
            throw new ResourceNotFoundException("No valid categories found");
        }

        Post post = new Post();
        post.setTitle(dto.title());
        post.setContent(dto.content());
        post.setAuthor(author);
        post.setCategories(categories);

        Post saved = postRepository.save(post);

        return PostMapper.toDTO(saved);
    }

    @Override
    public void givePermission(Long postId, String username){

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        User requester = getAuthenticatedUser();

        if(!post.getAuthor().getUsername().equals(requester.getUsername())){
            throw new AccessDeniedException("Only the author can give permissions");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        post.getAllowedUsers().add(user);
        postRepository.save(post);
    }

    @Override
    public void removePermission(Long postId, String username) {

        User requester = getAuthenticatedUser();

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        boolean isOwner = post.getAuthor().getId().equals(requester.getId());
        boolean isAdmin = requester.getRole().name().equals("ADMIN");

        if(!isOwner && !isAdmin){
            throw new AccessDeniedException("Only the author or admins can remove permissions");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        post.getAllowedUsers().remove(user);
        postRepository.save(post);
    }

    @Override
    public PostDTO findById(Long id) {

        Post found = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id:" + id));

        return PostMapper.toDTO(found);
    }

    @Override
    public List<PostDTO> findAll() {

        return postRepository.findAllByOrderByPublishedAtDesc()
                .stream()
                .map(PostMapper::toDTO)
                .toList();
    }

    @Override
    public List<PostDTO> findMine() {

        User requester = getAuthenticatedUser();

        return postRepository.findByAuthorId(requester.getId())
                .stream()
                .map(PostMapper::toDTO)
                .toList();
    }

    @Override
    public PostDTO updated(Long id, PostDTO dto) {

        User requester = getAuthenticatedUser();

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id:" + id));

        boolean isOwner = post.getAuthor().getId().equals(requester.getId());
        boolean isAllowed = post.getAllowedUsers().contains(requester);
        boolean isAdmin = requester.getRole().name().equals("ADMIN");

        if(!isOwner && !isAllowed && !isAdmin){
            throw new AccessDeniedException("You do not have permission to edit this post");
        }

        List<Category> categories = categoryRepository.findAllById(dto.categoryIds());
        if(categories.isEmpty()){
            throw new ResourceNotFoundException("No valid categories found");
        }

        post.setTitle(dto.title());
        post.setContent(dto.content());
        post.setCategories(categories);
        post.setPublishedAt(LocalDateTime.now());

        Post update = postRepository.save(post);

        return PostMapper.toDTO(update);
    }

    @Override
    public void deleted(Long id) {

        User requester = getAuthenticatedUser();

        Post post = postRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        boolean isOwner = post.getAuthor().getId().equals(requester.getId());
        boolean isAdmin = requester.getRole().name().equals("ADMIN");

        if(!isOwner && !isAdmin){
            throw new AccessDeniedException("only admins can delete posts");
        }

        postRepository.delete(post);
    }
}
