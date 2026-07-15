package dev.enes.pitchwars.web;

import dev.enes.pitchwars.domain.Room;

import java.util.List;

public final class GameStateMapper {
    private GameStateMapper() {
    }

    public static GameStateView toView(Room room){
        List<PlayerView> players = room.getPlayers().stream()
                .map(p->new PlayerView(p.getId(), p.getName()))
                .toList();


        String currentPrompt = room.getCurrentRound() != null
                ? room.getCurrentRound().getPrompt()
                : null;

        return new GameStateView(
                room.getCode(),
                room.getPhase().name(),
                room.getRoundNumber(),
                currentPrompt,
                players,
                room.getScores()
        );
    }
}
