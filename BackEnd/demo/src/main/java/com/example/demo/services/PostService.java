package com.example.demo.services;

import com.example.demo.dto.PostDTO;
import java.util.List;

public interface PostService {

    PostDTO created(PostDTO dto);

    PostDTO updated(Long id, PostDTO dto);

    void deleted(Long id);

    PostDTO findById(Long id);

    List<PostDTO> findAll();

    List<PostDTO> findMine(); // ou findMyPost()

    void givePermission(Long postId, String username);

    void removePermission(Long postId, String username);
}

