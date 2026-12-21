package com.example.Module4.controllers;

import com.example.Module4.dto.PostDTO;
import com.example.Module4.entity.PostEntity;
import com.example.Module4.exception.ResourceNotFoundException;
import com.example.Module4.repositories.PostRepository;
import com.example.Module4.services.PostService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
@RequiredArgsConstructor
public class PostController {

    @Autowired
    private PostService postService;
    @Autowired
    private PostRepository postRepository;

    @GetMapping("/allPost")
    public List<PostDTO> getPostAll() {
        return postService.getPostAll();
    }

    @PostMapping("/create")
    public PostDTO createPost(@RequestBody PostDTO postDTO) {
        return postService.createPost(postDTO);
    }

    @GetMapping("/getById/{postId}")
    public PostDTO getPostById(@PathVariable Long postId) {
        return postService.getPostById(postId);
    }

    @PutMapping("/updatePost/{postId}")
    public PostDTO updateById(@RequestBody PostDTO inputDTO, @PathVariable Long postId) {
        return postService.updateById(inputDTO, postId);
    }
}
