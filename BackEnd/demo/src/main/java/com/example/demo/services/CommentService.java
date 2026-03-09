package com.example.demo.services;

import com.example.demo.dto.CommentDTO;
import com.example.demo.dto.UpdateCommentDTO;

import java.util.List;

public interface CommentService {

    CommentDTO created(CommentDTO dto);

    List<CommentDTO> findByPost(Long postId);
    List<CommentDTO> findAll();
    List<CommentDTO> findAllPublic();

    CommentDTO update(Long id, UpdateCommentDTO dto);

    void deleted(Long id);
}
