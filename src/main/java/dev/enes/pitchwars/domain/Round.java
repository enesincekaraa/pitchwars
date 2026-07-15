package dev.enes.pitchwars.domain;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class Round {
    private final String prompt;
    private final Map<String,String> submissions = new HashMap<>();
    private final Map<String,String> votes = new HashMap<>();

    public Round(String prompt) {
        this.prompt = prompt;
    }

    public void submit(String playerId,String slogan){
        submissions.put(playerId,slogan);
    }

    public void vote(String voterId, String votedForPlayerId) {
        votes.put(voterId, votedForPlayerId);
    }

    public Map<String,Integer> tallyVotes() {
        Map<String,Integer> voteCounts = new HashMap<>();
        for (String voteForPlayerId : votes.values()) {
            voteCounts.merge(voteForPlayerId, 1, Integer::sum);

        }
        return voteCounts;
    }
}
