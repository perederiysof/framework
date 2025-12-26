package ru.vsu.web2.repository;

import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.vsu.web2.entity.Profile;

import java.util.Map;
import java.util.Optional;

@Repository
public class ProfileRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public ProfileRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    public Optional<Profile> findByLogin(String login) {
        return namedParameterJdbcTemplate.query(
                "SELECT user_id, login, password_hash FROM profile WHERE login = :login",
                Map.of("login", login),
                rs -> {
                    if (!rs.next()) return Optional.empty();
                    return Optional.of(new Profile(
                            rs.getLong("user_id"),
                            rs.getString("login"),
                            rs.getString("password_hash")
                    ));
                }
        );
    }

    public void create(String login, String password) {
        namedParameterJdbcTemplate.update(
                "INSERT INTO profile (login, password_hash) VALUES (:login, :password)",
                Map.of("login", login, "password", password)
        );
    }

    public boolean existsById(Long id) {
        return namedParameterJdbcTemplate.query(
                "SELECT 1 FROM profile WHERE user_id = :id LIMIT 1",
                Map.of("id", id),
                (ResultSetExtractor<Boolean>) rs -> rs.next()
        );
    }
}
