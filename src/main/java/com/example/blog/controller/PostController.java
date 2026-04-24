package com.example.blog.controller;

import com.example.blog.dto.PostRequest;
import com.example.blog.model.Post;
import com.example.blog.service.PostService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Post> create(@Valid @RequestBody PostRequest req) {
        Post post = new Post();
        post.setTitle(req.title);
        post.setContent(req.content);
        post.setCategory(req.category);
        post.setTags(req.tags);

        Post saved = service.create(post);

        return ResponseEntity
                .created(URI.create("/posts/" + saved.getId()))
                .body(saved);
    }

    // GET ALL + FILTER
    @GetMapping
    public List<Post> getAll(@RequestParam(required = false) String term) {
        return service.getAll(term);
    }

    // GET ONE
    @GetMapping("/{id}")
    public Post get(@PathVariable Long id) {
        return service.get(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Post update(@PathVariable Long id, @Valid @RequestBody PostRequest req) {
        Post post = new Post();
        post.setTitle(req.title);
        post.setContent(req.content);
        post.setCategory(req.category);
        post.setTags(req.tags);

        return service.update(id, post);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}