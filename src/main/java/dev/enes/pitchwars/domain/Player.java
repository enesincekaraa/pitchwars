package dev.enes.pitchwars.domain;

import lombok.Getter;

import java.util.UUID;

@Getter
public class Player {

    private final String id;
    private final String name;
    public Player(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
    }
}
