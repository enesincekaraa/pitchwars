package dev.enes.pitchwars.service;

import dev.enes.pitchwars.domain.Room;
import dev.enes.pitchwars.domain.RoomNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GameService {
    private final RoomRegistry roomRegistry;

    public GameService(RoomRegistry roomRegistry) {
        this.roomRegistry = roomRegistry;
    }

    public Room getRoom(String code){
        return requireRoom(code);
    }

    public Room startGame(String code){
        Room room = requireRoom(code);
        room.startGame();
        return room;
    }

    public Room submitPrompt(String code, String playerId, String prompt) {
        Room room = requireRoom(code);
        room.submitPrompt(playerId, prompt);
        return room;
    }

    public Room startRounds(String code) {
        Room room = requireRoom(code);
        room.startRounds();
        return room;
    }


    public Room submitSlogan(String code, String playerId, String slogan) {
        Room room = requireRoom(code);
        room.submitSlogan(playerId, slogan);
        return room;
    }

    public Room closeWriting(String code) {
        Room room = requireRoom(code);
        room.closeWriting();
        return room;
    }

    public Room castVote(String code, String voterId, String votedForPlayerId) {
        Room room = requireRoom(code);
        room.castVote(voterId, votedForPlayerId);
        return room;
    }

    public Room closeVotingAndScore(String code) {
        Room room = requireRoom(code);
        room.closeVotingAndScore();
        return room;
    }

    public Room advanceOrFinish(String code) {
        Room room = requireRoom(code);
        room.advanceOrFinish();
        return room;
    }

    private Room requireRoom(String code){
        return roomRegistry.findByCode(code)
                .orElseThrow(() -> new RoomNotFoundException(code));
    }
}
