// src/main/java/com/example/board/dto/PostCreateRequest.java
package com.example.board.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostCreateRequest(
        @NotBlank @Size(max = 120) String title,
        @NotBlank String content
) {}
