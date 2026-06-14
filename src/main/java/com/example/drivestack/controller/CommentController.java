package com.example.drivestack.controller;

import com.example.drivestack.dto.CommentDto;
import com.example.drivestack.model.Comment;
import com.example.drivestack.service.impl.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/{version}/comments", version = "v1")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/post/{postId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<CommentDto> createComment(@RequestBody Comment request, @PathVariable("postId") Long id) {
        return ResponseEntity.
                ok(commentService.createComment(request, id));
    }

}
