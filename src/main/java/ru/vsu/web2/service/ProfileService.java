package ru.vsu.web2.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.vsu.web2.dto.ProfileDTO;
import ru.vsu.web2.mapper.ProfileMapper;
import ru.vsu.web2.repository.ProfileRepository;
import ru.vsu.web2.request.ProfileCreateRequest;
import ru.vsu.web2.utils.PasswordHasher;

@Service
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final PasswordHasher passwordHasher;

    public ProfileService(ProfileRepository profileRepository, PasswordHasher passwordHasher) {
        this.profileRepository = profileRepository;
        this.passwordHasher = passwordHasher;
    }

    public ProfileDTO findByLogin(String login) {
        return profileRepository.findByLogin(login)
                .map(ProfileMapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден")
                );
    }

    public void create(ProfileCreateRequest createProfileRequest) {
        if (profileRepository.findByLogin(createProfileRequest.login()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Пользователь с таким именем уже существует");
        }
        String hashedPassword = passwordHasher.hashPassword(createProfileRequest.password());
        profileRepository.create(createProfileRequest.login(), hashedPassword);
    }

}
