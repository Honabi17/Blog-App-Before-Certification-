package com.example.demo.mapper;

import com.example.demo.dto.CommentDTO;
import com.example.demo.entity.Comment;
import com.example.demo.entity.Post;

public class CommentMapper {

    public static CommentDTO toDTO(Comment comment){
        if(comment == null){
            return null;
        }

        return new CommentDTO(
                comment.getId(),
                comment.getContent(),
                comment.getPost().getId(),
                comment.getAuthor().getId(),
                comment.getAuthor().getUsername(),
                comment.getPost().getTitle(),
                comment.getCommentedAt(),
                comment.getEditedAt(),
                comment.getEditedBy() !=null ? comment.getEditedBy().getUsername() : null
        );
    }
}
