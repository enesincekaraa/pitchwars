package dev.enes.pitchwars.web;

public record SubmitPromptRequest(
        String playerId,
        String prompt
) {
}
