package dev.enes.pitchwars.domain;

import lombok.Getter;

import java.util.*;

@Getter
public class Room {
    private final String code;
    private final List<Player> players =  new ArrayList<>();

    private GamePhase phase = GamePhase.LOBBY;
    private int roundNumber = 0;
    private Round currentRound;
    private final Map<String,Integer> scores = new HashMap<>();
    private final Map<String, String> promptSubmissions = new HashMap<>();
    private final List<String> promptPool = new ArrayList<>();


    private static final int MIN_PLAYERS = 2;


    public Room(String code) {
        this.code = code;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }


    public void startGame(){

        if (phase != GamePhase.LOBBY){
            throw new GameRuleException("Oyun sadece lobideyken başlatılabilir.");
        }

        if (players.size()<MIN_PLAYERS){
            throw new GameRuleException("Oyunu başlatmak için en az " + MIN_PLAYERS + " oyuncu gerekli.");

        }
        scores.clear();

        for (Player player :players){
            scores.put(player.getId(),0);
        }
        promptSubmissions.clear();
        promptPool.clear();
        roundNumber = 0;
        phase=GamePhase.COLLECTING_PROMPTS;
    }

    public void submitPrompt(String playerId,String prompt){
        if (phase != GamePhase.COLLECTING_PROMPTS){
            throw new GameRuleException("Şu an prompt gönderme zamanı değil.");

        }
        if (!containsPlayer(playerId)){
            throw new GameRuleException("Bu oyuncu odaya ait değil.");
        }
        promptSubmissions.put(playerId,prompt);
    }

    public void startRounds(){
        if (phase != GamePhase.COLLECTING_PROMPTS){
            throw new GameRuleException("Turlar sadece prompt toplama fazından sonra başlar.");
        }
        if (promptSubmissions.isEmpty()){
            throw new GameRuleException("Havuzda hiç ürün yok, turlar başlayamaz.");
        }
        promptPool.addAll(promptSubmissions.values());
        Collections.shuffle(promptPool);
        startNextRound();
    }

    public void submitSlogan(String playerId, String slogan){
        if (phase != GamePhase.WRITING){
            throw new GameRuleException("Şu an slogan yazma zamanı değil.");
        }
        if (!containsPlayer(playerId)){
            throw new GameRuleException("Bu oyuncu odaya ait değil.");

        }
        currentRound.submit(playerId,slogan);
    }


    public void closeWriting(){
        if (phase != GamePhase.WRITING){
            throw new GameRuleException("Yazma fazında değiliz.");

        }
        phase=GamePhase.VOTING;
    }

    public void castVote(String voterId,String votedForPlayerId){
        if (phase != GamePhase.VOTING){
            throw new GameRuleException("Şu an oylama zamanı değil.");
        }
        if (!containsPlayer(voterId)){
            throw new GameRuleException("Oy veren oyuncu odaya ait değil.");

        }
        if (voterId.equals(votedForPlayerId)){
            throw new GameRuleException("Kendi sloganına oy veremezsin.");
        }
        if (!currentRound.getSubmissions().containsKey(votedForPlayerId)){
            throw new GameRuleException("Oy verilen slogan bu turda yok.");

        }
        currentRound.vote(voterId,votedForPlayerId);
    }

    public void closeVotingAndScore(){
        if (phase != GamePhase.VOTING){
            throw new GameRuleException("Oylama fazında değiliz.");

        }
        Map<String,Integer> roundVotes = currentRound.tallyVotes();
        for (Map.Entry<String,Integer> entry : roundVotes.entrySet()){
            scores.merge(entry.getKey(), entry.getValue(), Integer::sum);

        }
        phase=GamePhase.RESULTS;
    }

    public void advanceOrFinish(){
        if (phase != GamePhase.RESULTS){
            throw new GameRuleException("Sonuç fazında değiliz.");
        }
        if (promptPool.isEmpty()){
            phase=GamePhase.GAME_OVER;
        }else {
            startNextRound();
        }
    }

    public Optional<String> championId(){
        return scores.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }




    private void startNextRound(){
        String prompt = promptPool.removeLast();
        currentRound=new Round(prompt);
        roundNumber++;
        phase=GamePhase.WRITING;
    }
    private boolean containsPlayer(String playerId){
        return players.stream().anyMatch(p->p.getId().equals(playerId));
    }
}
