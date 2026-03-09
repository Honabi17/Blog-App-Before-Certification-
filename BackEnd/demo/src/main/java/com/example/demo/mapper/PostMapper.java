package com.example.demo.mapper;

import com.example.demo.dto.PostDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.Post;

public class PostMapper {
    public static PostDTO toDTO(Post post) {

        return new PostDTO(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCategories()
                        .stream()
                        .map(Category::getId)
                        .toList(),
                post.getAuthor().getId(),
                post.getAuthor().getUsername()
        );
    }
}
