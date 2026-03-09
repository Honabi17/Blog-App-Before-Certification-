package com.example.demo.repositories;

import com.example.demo.dto.PostDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface PostRepository extends JpaRepository<Post,Long> {

    List<Post> findByAuthorId(Long authorId);
    List<Post> findAllByOrderByPublishedAtDesc();

    long countByAuthorId(Long AuthorId);
    long countByAllowedUsersContains(User user);
    long countByCategoriesContains(Category category);

    @Query("""
   SELECT FUNCTION('FORMATDATETIME', p.createdAt, 'yyyy-MM') AS month,
          COUNT(p)
   FROM Post p
   WHERE p.author.id = :userId AND p.createdAt IS NOT NULL
   GROUP BY FUNCTION('FORMATDATETIME', p.createdAt, 'yyyy-MM')
   ORDER BY month
   """)
    List<Object[]> countByAuthorPerMonth(Long userId);
}
