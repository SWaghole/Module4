package com.example.Module4.services;

import com.example.Module4.dto.PostDTO;

import java.util.List;

public interface PostService {

    List<PostDTO> getPostAll();

    PostDTO createPost(PostDTO postDTO);

    PostDTO getPostById(Long postId);

    PostDTO updateById(PostDTO inputPost, Long postId);
}
