package dev.enes.pitchwars.service;

import dev.enes.pitchwars.domain.Room;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class RoomRegistry {

    private final Map<String, Room>  rooms = new HashMap<>();


    public void save(Room room) {
        rooms.put(room.getCode(), room);
    }

    public Optional<Room> findByCode(String code) {
        return Optional.ofNullable(rooms.get(code));
    }

    public boolean existsByCode(String code) {
        return rooms.containsKey(code);
    }
}
