package com.example.demo.services.impl;


import com.example.demo.repositories.CommentRepository;
import com.example.demo.repositories.PostRepository;
import com.example.demo.services.StatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatsServiceImpl implements StatsService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;


    private Map<String, Long> convert(List<Object[]> rows) {

        Map<String, Long> map = new LinkedHashMap<>();

        for (Object[] row : rows) {
            String month = (String) row[0]; Long count = ((Number) row[1]).longValue();

            if (month != null) {
                map.put(month, count);
            }
        }
        return map;

    }

    public Map<String, Object> getActivity(Long userId) {

        Map<String, Long> posts = convert(postRepository.countByAuthorPerMonth(userId));
        Map<String, Long> comments = convert(commentRepository.countByAuthorPerMonth(userId));

        return Map.of( "posts", posts, "comments", comments );
    }
}
