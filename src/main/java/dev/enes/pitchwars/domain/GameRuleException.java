package dev.enes.pitchwars.domain;

public class GameRuleException extends RuntimeException{
    public GameRuleException(String message){
        super(message);
    }
}
