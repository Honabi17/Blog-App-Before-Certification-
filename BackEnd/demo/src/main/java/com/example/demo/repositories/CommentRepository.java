package com.example.demo.repositories;

import com.example.demo.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPostIdOrderByCommentedAtAsc(Long postId);

    long countByAuthorId(Long authorId);

    @Query("""
   SELECT FUNCTION('FORMATDATETIME', c.commentedAt, 'yyyy-MM') AS month,
          COUNT(c)
   FROM Comment c
   WHERE c.author.id = :userId AND c.commentedAt IS NOT NULL
   GROUP BY FUNCTION('FORMATDATETIME', c.commentedAt, 'yyyy-MM')
   ORDER BY month
   """)
    List<Object[]> countByAuthorPerMonth(Long userId);
}
