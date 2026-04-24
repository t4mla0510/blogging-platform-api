package com.example.blog.service;

import com.example.blog.model.Post;
import com.example.blog.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository repo;

    public PostService(PostRepository repo) {
        this.repo = repo;
    }

    public Post create(Post post) {
        return repo.save(post);
    }

    public Post get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    public List<Post> getAll(String term) {
        if (term != null && !term.isEmpty()) {
            return repo
                .findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                    term, term, term
                );
        }
        return repo.findAll();
    }

    public Post update(Long id, Post updated) {
        Post post = get(id);
        post.setTitle(updated.getTitle());
        post.setContent(updated.getContent());
        post.setCategory(updated.getCategory());
        post.setTags(updated.getTags());
        return repo.save(post);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Post not found");
        }
        repo.deleteById(id);
    }
}