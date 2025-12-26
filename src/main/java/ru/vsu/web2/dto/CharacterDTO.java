package ru.vsu.web2.dto;

public record CharacterDTO(
        Long id,
        String name,
        int level,
        Long userId
) {}
