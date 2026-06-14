package com.example.drivestack.service;

import com.example.drivestack.dto.CommentDto;
import com.example.drivestack.dto.PostDto;
import com.example.drivestack.model.Post;

import java.util.List;


public interface IPostService {
    public List<PostDto> getAllPosts();

    public PostDto createPost(Post post);

    void deletePost(Long postId);
}
