package ru.vsu.web2.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.vsu.web2.dto.CharacterDTO;
import ru.vsu.web2.entity.Character;
import ru.vsu.web2.mapper.CharacterMapper;
import ru.vsu.web2.repository.CharacterRepository;
import ru.vsu.web2.repository.ProfileRepository;
import ru.vsu.web2.request.CharacterCreateRequest;
import ru.vsu.web2.request.CharacterEditRequest;

import java.util.List;

@Service
public class CharacterService {
    private final CharacterRepository characterRepository;
    private final ProfileRepository profileRepository;

    public CharacterService(CharacterRepository characterRepository, ProfileRepository profileRepository) {
        this.characterRepository = characterRepository;
        this.profileRepository = profileRepository;
    }

    public CharacterDTO getCharacterById(Long id) {
        return characterRepository.findById(id)
                .map(CharacterMapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Персонаж не найден")
                );
    }

    public void createCharacter(CharacterCreateRequest createRequest) {
        if (!profileRepository.existsById(createRequest.userId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Профиль не найден");
        }
        Character character = new Character(createRequest.name(), createRequest.level(), createRequest.userId());
        characterRepository.save(character);
    }

    public void editCharacter(Long id, CharacterEditRequest editRequest) {
        Character character = characterRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Персонаж не найден"));
        if (editRequest.name() != null) {
            character.setName(editRequest.name());
        }
        if (editRequest.level() != null) {
            character.setLevel(editRequest.level());
        }
        characterRepository.update(character);
    }

    public void deleteCharacter(Long id) {
        if (!characterRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Персонаж не найден");
        }
        characterRepository.delete(id);
    }

    public List<CharacterDTO> getCharacterByName(String name) {
        List<Character> characters = characterRepository.findByName(name);
        return characters.stream()
                .map(CharacterMapper::toDTO)
                .toList();
    }
}
