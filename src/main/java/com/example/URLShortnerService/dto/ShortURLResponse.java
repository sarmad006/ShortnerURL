package com.example.URLShortnerService.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShortURLResponse {

    private String shortCode;
    private String shortURL;
    private String originalURL;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
}