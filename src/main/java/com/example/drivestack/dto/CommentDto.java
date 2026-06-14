package com.example.drivestack.dto;

import java.time.Instant;

public record CommentDto(Long id, String commentText, Instant commentedDate, Long postId) {

}
