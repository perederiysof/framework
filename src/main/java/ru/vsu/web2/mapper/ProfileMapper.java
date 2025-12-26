package ru.vsu.web2.mapper;

import ru.vsu.web2.dto.ProfileDTO;
import ru.vsu.web2.entity.Profile;

public class ProfileMapper {
    public static ProfileDTO toDTO(Profile profile) {
        return new ProfileDTO(profile.getId(), profile.getLogin());
    }
}
