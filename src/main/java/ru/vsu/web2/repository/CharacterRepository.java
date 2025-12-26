package ru.vsu.web2.repository;

import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.vsu.web2.entity.Character;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class CharacterRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public CharacterRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    public Optional<Character> findById(Long id) {
        return namedParameterJdbcTemplate.query(
                "SELECT char_id, char_name, level, profile_id FROM character WHERE char_id = :id",
                Map.of("id", id),
                rs -> {
                    if (!rs.next()) return Optional.empty();
                    return Optional.of(new Character(
                            rs.getLong("char_id"),
                            rs.getString("char_name"),
                            rs.getInt("level"),
                            rs.getLong("profile_id")
                    ));
                }
        );
    }

    public boolean existsById(Long id) {
        return namedParameterJdbcTemplate.query(
                "SELECT 1 FROM character WHERE char_id = :id LIMIT 1",
                Map.of("id", id),
                (ResultSetExtractor<Boolean>) rs -> rs.next()
        );
    }

    public void save(Character character) {
        namedParameterJdbcTemplate.update(
                "INSERT INTO character (char_name, level, profile_id) VALUES (:name, :level, :userId)",
                Map.of("name", character.getName(), "level", character.getLevel(), "userId", character.getProfileId())
        );
    }

    public void update(Character character) {
        namedParameterJdbcTemplate.update(
                "UPDATE character SET char_name = :name, level = :level WHERE char_id = :id",
                Map.of("name", character.getName(), "level", character.getLevel(), "id", character.getId())
        );
    }

    public void delete(Long id) {
        namedParameterJdbcTemplate.update(
                "DELETE FROM character WHERE char_id = :id",
                Map.of("id", id)
        );
    }

    public List<Character> findByName(String name) {
        return namedParameterJdbcTemplate.query(
                "SELECT * FROM character WHERE char_name LIKE :name",
                Map.of("name", String.format("%%%s%%", name)),
                (rs, rowNum) -> new Character(
                        rs.getLong("char_id"),
                        rs.getString("char_name"),
                        rs.getInt("level"),
                        rs.getLong("profile_id")
                )
        );
    }
}
