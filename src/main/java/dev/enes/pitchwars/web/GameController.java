package dev.enes.pitchwars.web;

import dev.enes.pitchwars.service.GameService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rooms/{code}")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public GameStateView getState(@PathVariable String code) {
        return GameStateMapper.toView(gameService.getRoom(code));
    }

    @PostMapping("/start")
    public GameStateView startGame(@PathVariable String code) {
        return GameStateMapper.toView(gameService.startGame(code));
    }

    @PostMapping("/prompts")
    public GameStateView submitPrompt(@PathVariable String code,
                                      @RequestBody SubmitPromptRequest request) {
        return GameStateMapper.toView(
                gameService.submitPrompt(code, request.playerId(), request.prompt()));
    }

    @PostMapping("/start-rounds")
    public GameStateView startRounds(@PathVariable String code) {
        return GameStateMapper.toView(gameService.startRounds(code));
    }

    @PostMapping("/slogans")
    public GameStateView submitSlogan(@PathVariable String code,
                                      @RequestBody SubmitSloganRequest request) {
        return GameStateMapper.toView(
                gameService.submitSlogan(code, request.playerId(), request.slogan()));
    }

    @PostMapping("/close-writing")
    public GameStateView closeWriting(@PathVariable String code) {
        return GameStateMapper.toView(gameService.closeWriting(code));
    }

    @PostMapping("/votes")
    public GameStateView castVote(@PathVariable String code,
                                  @RequestBody CastVoteRequest request) {
        return GameStateMapper.toView(
                gameService.castVote(code, request.voterId(), request.votedForPlayerId()));
    }

    @PostMapping("/close-voting")
    public GameStateView closeVoting(@PathVariable String code) {
        return GameStateMapper.toView(gameService.closeVotingAndScore(code));
    }

    @PostMapping("/advance")
    public GameStateView advance(@PathVariable String code) {
        return GameStateMapper.toView(gameService.advanceOrFinish(code));
    }
}