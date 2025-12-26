package ru.vsu.web2.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.vsu.web2.dto.CharacterDTO;
import ru.vsu.web2.dto.ProfileDTO;
import ru.vsu.web2.request.CharacterCreateRequest;
import ru.vsu.web2.request.CharacterEditRequest;
import ru.vsu.web2.request.ProfileCreateRequest;
import ru.vsu.web2.service.CharacterService;
import ru.vsu.web2.service.ProfileService;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1")
public class ApiController {
    private final ProfileService profileService;
    private final CharacterService characterService;

    public ApiController(ProfileService profileService, CharacterService characterService) {
        this.profileService = profileService;
        this.characterService = characterService;
    }
@GetMapping(value = "/", produces = "text/html")
public String root() {
    return "redirect:/swagger-ui/index.html";
}

    @Operation(summary = "Поиск пользователя по логину")
    @GetMapping("/user/by-login/{login}")
    public ProfileDTO findByLogin(@PathVariable String login) {
        return profileService.findByLogin(login);
    }

    @Operation(summary = "Создать профиль")
    @PostMapping("/user/create")
    public ResponseEntity<?> create(@RequestBody @Valid ProfileCreateRequest profileCreateRequest) {
        profileService.create(profileCreateRequest);
        return ResponseEntity.ok("Профиль создан");
    }

    @Operation(summary = "Поиск персонажа по айди")
    @GetMapping("/character/by-id/{id}")
    public CharacterDTO findById(@PathVariable Long id) {
        return characterService.getCharacterById(id);
    }

    @Operation(summary = "Создать персонажа")
    @PostMapping("/character/create")
    public ResponseEntity<?> create(@RequestBody @Valid CharacterCreateRequest characterCreateRequest) {
        characterService.createCharacter(characterCreateRequest);
        return ResponseEntity.ok("Персонаж создан");
    }

    @Operation(summary = "Изменение персонажа")
    @PatchMapping("/character/edit/{id}")
    public ResponseEntity<?> edit(@PathVariable Long id, @Valid @RequestBody CharacterEditRequest characterEditRequest) {
        characterService.editCharacter(id, characterEditRequest);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Удаление персонажа")
    @DeleteMapping("/character/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        characterService.deleteCharacter(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Поиск персонажа по части имени")
    @GetMapping("/character/by-name")
    public List<CharacterDTO> findByName(@RequestParam String query) {
        return characterService.getCharacterByName(query);
    }
}
