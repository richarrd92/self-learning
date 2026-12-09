package com.example.rest_client.client.dtos;

public record TodoDto(Long userId, Long id, String title, boolean completed) {}
