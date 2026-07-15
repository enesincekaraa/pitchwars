package dev.enes.pitchwars.service;

import dev.enes.pitchwars.domain.Player;
import dev.enes.pitchwars.domain.Room;
import dev.enes.pitchwars.domain.RoomNotFoundException;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
public class RoomService {

    private static final String ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final int CODE_LENGTH = 4;

    private final SecureRandom random = new SecureRandom();
    private final RoomRegistry roomRegistry;
    public RoomService(RoomRegistry roomRegistry) {
        this.roomRegistry = roomRegistry;
    }

    public Room createRoom(){
        String code = generateUniqueCode();
        Room room = new Room(code);
        roomRegistry.save(room);
        return room;
    }

    public Player joinRoom(String code,String playerName){
        Room room = roomRegistry.findByCode(code).orElseThrow(
                ()-> new RoomNotFoundException(code));
        Player player = new Player(playerName);
        room.addPlayer(player);
        return player;
    }

    private String generateUniqueCode(){
        String code;

        do {
            code= generateCode();
        }while (roomRegistry.existsByCode(code));
        return code;
    }

    private String generateCode() {
        StringBuilder sb = new StringBuilder(CODE_LENGTH);
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }


}
