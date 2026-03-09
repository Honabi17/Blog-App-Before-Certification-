package com.example.demo.controllers;

import com.example.demo.entity.User;
import com.example.demo.exceptions.UnauthorizedException;
import com.example.demo.repositories.CategoryRepository;
import com.example.demo.repositories.CommentRepository;
import com.example.demo.repositories.PostRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.StatsService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final StatsService statsService;

    public StatsController(
            PostRepository postRepository,
            CategoryRepository categoryRepository,
            CommentRepository commentRepository,
            UserRepository userRepository,
            StatsService statsService
    ){
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.statsService = statsService;
    }

    private User getAuthenticatedUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new UnauthorizedException("User not authenticated"));
    }

    @GetMapping("/me")
    public Map<String, Object> myStats(){

        User user = getAuthenticatedUser();

        long postsCreated = postRepository.countByAuthorId(user.getId());
        long categoriesCreated = categoryRepository.countByOwnerId(user.getId());
        long commentsMade = commentRepository.countByAuthorId(user.getId());

        long postsAllowed = postRepository.countByAllowedUsersContains(user);
        long categoriesAllowed = categoryRepository.countByAllowedUsersContains(user);

        return Map.of(
                "postCreated", postsCreated,
                "categoriesCreated", categoriesCreated,
                "commentsMade", commentsMade,
                "postsAllowed", postsAllowed,
                "categoriesAllowed", categoriesAllowed
        );
    }

    @GetMapping("/posts-per-category")
    public Map<String, Long> postsPerCategory() {
        return categoryRepository.findAll().stream()
                .collect(Collectors.toMap(
                        c -> c.getName(),
                        c -> postRepository.countByCategoriesContains(c)
                ));
    }

    @GetMapping("/activity")
    public Map<String, Object> activity() {
        User user = getAuthenticatedUser();

        return statsService.getActivity(user.getId());
    }


}
