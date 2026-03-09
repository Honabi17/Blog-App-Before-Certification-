package com.example.demo.repositories;

import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByName(String name);
    List<Category> findByOwnerId(Long ownerId);
    long countByOwnerId(Long ownerId);
    long countByAllowedUsersContains(User user);

    @Query(""" 
        SELECT FUNCTION('FORMATDATETIME', c.createdAt, 'yyyy-MM') AS month, 
               COUNT(c) 
        FROM Category c 
        WHERE c.owner.id = :userId 
        GROUP BY FUNCTION('FORMATDATETIME', c.createdAt, 'yyyy-MM') 
        ORDER BY month 
        """)
    List<Object[]> countByOwnerPerMonth(Long userId);
}
