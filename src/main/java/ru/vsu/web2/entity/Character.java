package ru.vsu.web2.entity;

public class Character {
    private Long id;
    private String name;
    private int level;
    private Long profileId;

    public Character(Long id, String name, int level, Long profileId) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.profileId = profileId;
    }

    public Character(String name, int level, Long profileId) {
        this.name = name;
        this.level = level;
        this.profileId = profileId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }
}
