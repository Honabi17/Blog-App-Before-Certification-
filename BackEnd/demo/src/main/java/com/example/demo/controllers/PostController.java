package com.example.demo.controllers;


import com.example.demo.dto.PostDTO;
import com.example.demo.services.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService){
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<PostDTO> created(@Valid @RequestBody PostDTO dto){
        PostDTO create = postService.created(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(create);
    }

    @PostMapping("/{id}/permissions")
    public ResponseEntity<?> givePermission(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        postService.givePermission(id, body.get("username"));
        return ResponseEntity.ok("Permission granted");
    }

    @DeleteMapping("/{id}/permissions/{username}")
    public ResponseEntity<?> removePermission(
            @PathVariable Long id,
            @PathVariable String username
    ) {
        postService.removePermission(id, username);
        return ResponseEntity.ok("Permission removed");
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDTO> findById(@PathVariable Long id){
        PostDTO found = postService.findById(id);
        return ResponseEntity.ok(found);
    }

    @GetMapping
    public ResponseEntity<List<PostDTO>> findAll(){
        List<PostDTO> posts = postService.findAll();
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/mine")
    public ResponseEntity<List<PostDTO>> findMine() {
        return ResponseEntity.ok(postService.findMine());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDTO> updated(@PathVariable Long id, @Valid @RequestBody PostDTO dto){
        PostDTO update = postService.updated(id, dto);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleted(@PathVariable Long id){
        postService.deleted(id);
        return ResponseEntity.noContent().build();
    }
}

