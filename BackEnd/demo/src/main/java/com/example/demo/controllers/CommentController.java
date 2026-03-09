package com.example.demo.controllers;

import com.example.demo.dto.CommentDTO;
import com.example.demo.dto.UpdateCommentDTO;
import com.example.demo.services.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService){

        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<CommentDTO> created(@Valid @RequestBody CommentDTO dto){

        CommentDTO created = commentService.created(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<List<CommentDTO>> findByPost(@PathVariable Long postId){
        return ResponseEntity.ok(commentService.findByPost(postId));
    }

    @GetMapping
    public ResponseEntity<List<CommentDTO>> findAll() {
        return ResponseEntity.ok(commentService.findAll());
    }

    @GetMapping("/public")
    public ResponseEntity<List<CommentDTO>> findAllPublic(){
        return ResponseEntity.ok(commentService.findAllPublic());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCommentDTO dto
    ){
        CommentDTO updated = commentService.update(id, dto);

        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<CommentDTO> deleted(@PathVariable Long id){

        commentService.deleted(id);

        return ResponseEntity.noContent().build();
    }
}
