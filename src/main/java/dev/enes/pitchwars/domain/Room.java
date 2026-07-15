package dev.enes.pitchwars.domain;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Room {
    private final String code;
    private final List<Player> players =  new ArrayList<>();
    public Room(String code) {
        this.code = code;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }
}
