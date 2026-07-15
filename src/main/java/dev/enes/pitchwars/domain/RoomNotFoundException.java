package dev.enes.pitchwars.domain;

public class RoomNotFoundException extends RuntimeException{
    public RoomNotFoundException(String code){
        super("Oda bulunamadı: " + code);
    }
}
