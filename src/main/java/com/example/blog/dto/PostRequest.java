package com.example.blog.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class PostRequest {

    @NotBlank
    public String title;

    @NotBlank
    public String content;

    public String category;

    public List<String> tags;
}