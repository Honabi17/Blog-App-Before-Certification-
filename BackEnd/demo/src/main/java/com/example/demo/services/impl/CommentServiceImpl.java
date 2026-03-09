package com.example.demo.services.impl;

import com.example.demo.dto.CommentDTO;
import com.example.demo.dto.UpdateCommentDTO;
import com.example.demo.entity.Comment;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.Role;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.exceptions.UnauthorizedException;
import com.example.demo.mapper.CommentMapper;
import com.example.demo.repositories.CommentRepository;
import com.example.demo.repositories.PostRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.CommentService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;


@Service
@Transactional
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public CommentServiceImpl(
            CommentRepository commentRepository,
            UserRepository userRepository,
            PostRepository postRepository){

        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    private User getAuthenticatedUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new UnauthorizedException("User not authenticated"));
    }

    @Override
    public CommentDTO created(CommentDTO dto) {

        User author = getAuthenticatedUser();

        Post post = postRepository.findById(dto.postId())
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        Comment comment = new Comment();
        comment.setContent(dto.content());
        comment.setCommentedAt(LocalDateTime.now());
        comment.setAuthor(author);
        comment.setPost(post);

        Comment save = commentRepository.save(comment);

        return CommentMapper.toDTO(save);
    }

    @Override
    public List<CommentDTO> findByPost(Long postId) {
        return commentRepository.findByPostIdOrderByCommentedAtAsc(postId)
                .stream()
                .map(CommentMapper::toDTO)
                .toList();
    }

    @Override
    public List<CommentDTO> findAll() {
        User current = getAuthenticatedUser();
        boolean isAdmin = current.getRole() == Role.ADMIN;

        List<Comment> comments = commentRepository.findAll();

        if(isAdmin){
            return comments.stream()
                    .map(CommentMapper::toDTO)
                    .toList();
        }

        return comments.stream()
                .filter(c -> c.getPost().getAuthor().getId().equals(current.getId())
                        ||
                        !Collections.disjoint(
                                current.getAllowedCategories(),
                                c.getPost().getCategories())
                )
                .map(CommentMapper::toDTO)
                .toList();
    }

    @Override
    public List<CommentDTO> findAllPublic() {
        return commentRepository.findAll()
                .stream()
                .map(CommentMapper::toDTO)
                .toList();
    }

    @Override
    public CommentDTO update(Long id, UpdateCommentDTO dto) {
        User requester = getAuthenticatedUser();

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id:" + id));

        boolean isOwner = requester.getId().equals(comment.getAuthor().getId());
        boolean isAdmin = requester.getRole().name().equals("ADMIN");
        boolean hasCategoryPermission = !Collections.disjoint(
                requester.getAllowedCategories(),
                comment.getPost().getCategories()
        );

        if(!isOwner && !isAdmin && !hasCategoryPermission){
            throw new AccessDeniedException("You cannot edit this comment");
        }

        comment.setContent(dto.content());
        comment.setEditedAt(LocalDateTime.now());
        comment.setCommentedAt(LocalDateTime.now());

        Comment saved = commentRepository.save(comment);

        return CommentMapper.toDTO(saved);
    }


    @Override
    public void deleted(Long id) {

        User requester = getAuthenticatedUser();

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        boolean isOwner = requester.getId().equals(comment.getAuthor().getId());
        boolean isAdmin = requester.getRole().name().equals("ADMIN");
        boolean hasCategoryPermission = !Collections.disjoint(
                requester.getAllowedCategories(),
                comment.getPost().getCategories()
        );

        if (!isOwner && !isAdmin && !hasCategoryPermission){
            throw new AccessDeniedException("You cannot delete this comment");
        }

        commentRepository.delete(comment);
    }
}
