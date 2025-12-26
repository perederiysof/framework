package ru.vsu.web2.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CharacterEditRequest(
        @Size(min = 1, message = "Имя не должно быть пустым")
        String name,
        @Positive(message = "Уровень должен быть целым положительным числом")
        Integer level
) {}
