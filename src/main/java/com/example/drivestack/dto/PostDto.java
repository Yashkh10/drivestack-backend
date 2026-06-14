package com.example.drivestack.dto;

import java.time.Instant;

public record PostDto(Long id, String title, String description, Instant createdDate) {

}
