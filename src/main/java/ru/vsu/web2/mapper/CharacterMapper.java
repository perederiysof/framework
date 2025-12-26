package ru.vsu.web2.mapper;

import ru.vsu.web2.entity.Character;
import ru.vsu.web2.dto.CharacterDTO;

public class CharacterMapper {
    public static CharacterDTO toDTO(Character character) {
        return new CharacterDTO(
                character.getId(),
                character.getName(),
                character.getLevel(),
                character.getProfileId()
        );
    }
}
