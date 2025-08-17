// src/main/java/com/example/board/service/PostService.java
package com.example.board.service;

import com.example.board.domain.Post;
import com.example.board.dto.PostCreateRequest;
import com.example.board.dto.PostResponse;
import com.example.board.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {
    private final PostRepository postRepository;

    @Transactional
    public PostResponse create(PostCreateRequest req) {
        Post saved = postRepository.save(Post.create(req.title(), req.content()));
        return new PostResponse(saved.getId(), saved.getTitle(), saved.getContent());
    }

    @Transactional
    public void delete(Long id) {
        if (!postRepository.existsById(id)) {
            throw new IllegalArgumentException("게시글이 존재하지 않습니다: id=" + id);
        }
        postRepository.deleteById(id);
    }
}
