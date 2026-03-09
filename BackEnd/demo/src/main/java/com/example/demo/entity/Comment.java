package com.example.demo.entity;

import com.example.demo.entity.baseEntity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "comments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Comment extends BaseEntity {

    @NotBlank(message = "Comment content is required")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    private LocalDateTime commentedAt;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

    private LocalDateTime editedAt;

    @ManyToOne
    @JoinColumn(name = "editedAt_by")
    private User editedBy;


    // just for test
    public Comment(Long id, String content, LocalDateTime commentedAt, User author, Post post) {
        this.setId(id);
        this.content = content;
        this.commentedAt = commentedAt;
        this.author = author;
        this.post = post;
    }
}
