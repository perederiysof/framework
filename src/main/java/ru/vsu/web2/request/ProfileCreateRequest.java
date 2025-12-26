package ru.vsu.web2.request;

import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public record ProfileCreateRequest(
        @Length(min = 4, message = "Логин должен быть минимум 4 символа")
        String login,
        @Length(min = 6, message = "Пароль должен быть минимум 6 символов")
        @Pattern(regexp = ".*\\d.*", message = "В пароле должна быть как минимум 1 цифра")
        String password
) {
}
