package com.example.drivestack.service;

import com.example.drivestack.dto.CommentDto;
import com.example.drivestack.model.Comment;

import java.util.List;

public interface ICommentService {
    public CommentDto createComment(Comment comment, Long postId);

    public List<CommentDto> getCommentsForPost(Long postId);

}
