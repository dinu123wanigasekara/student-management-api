package com.ousl.cloud.demo.dto;

public record StudentDto(
        Long id,
        String name,
        String email,
        String course
) {
}