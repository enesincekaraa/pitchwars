package dev.enes.pitchwars.web;

import dev.enes.pitchwars.domain.Player;
import dev.enes.pitchwars.domain.Room;
import dev.enes.pitchwars.service.RoomService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @PostMapping
    public CreateRoomResponse createRoom(){
        Room room = roomService.createRoom();
        return new CreateRoomResponse(room.getCode());
    }

    @PostMapping("/{code}/players")
    public JoinRoomResponse joinRoom(@PathVariable String code, @RequestBody JoinRoomRequest req){
        Player player = roomService.joinRoom(code, req.name());
        return new JoinRoomResponse(player.getId(), player.getName());
    }


}
