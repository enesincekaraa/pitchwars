package dev.enes.pitchwars.web;

import java.util.List;
import java.util.Map;

public record GameStateView (
        String code,
        String phase,
        int roundNumber,
        String currentPrompt,
        List<PlayerView> players,
        Map<String,Integer> scores
){
}
