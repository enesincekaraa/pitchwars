package dev.enes.pitchwars.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class RoomTest {

    private Room room;
    private Player ali;
    private Player veli;

    @BeforeEach
    void setUp() {
        room = new Room("TEST");

        ali=new Player("Ali");
        veli=new Player("Veli");

        room.addPlayer(ali);
        room.addPlayer(veli);
    }

    @Test
    @DisplayName("Oyun başlatıldığında 'Prompt Toplama' aşamasına geçmelidir")
    void startGame_shouldMoveToCollectingPromptsPhase(){
        room.startGame();

        assertThat(room.getPhase()).isEqualTo(GamePhase.COLLECTING_PROMPTS);
    }

    @Test
    @DisplayName("Tam bir tur tamamlandığında, her oyuncu aldığı oya göre puanlandırılmalıdır")
    void fullRound_shouldScoreEachPlayerByVotesReceived(){

        room.startGame();

        room.submitPrompt(ali.getId(),"Küs sünger");
        room.submitPrompt(veli.getId(), "Yalan söyleyince sıkan yüzük");
        room.startRounds();


        room.submitSlogan(ali.getId(), "Ali'nin sloganı");
        room.submitSlogan(veli.getId(), "Veli'nin sloganı");

        room.closeWriting();

        room.castVote(ali.getId(),veli.getId());
        room.castVote(veli.getId(),ali.getId());
        room.closeVotingAndScore();


        assertThat(room.getScores().get(ali.getId())).isEqualTo(1);
        assertThat(room.getScores().get(veli.getId())).isEqualTo(1);


    }

    @Test
    @DisplayName("Kendine oy verme işlemi reddedilmelidir")
    void castVote_shouldRejectSelfVote() {
        room.startGame();
        room.submitPrompt(ali.getId(), "Küs sünger");
        room.submitPrompt(veli.getId(), "Yalan söyleyince sıkan yüzük");
        room.startRounds();
        room.submitSlogan(ali.getId(), "Ali'nin sloganı");
        room.submitSlogan(veli.getId(), "Veli'nin sloganı");

        room.closeWriting();


        assertThatThrownBy(()-> room.castVote(ali.getId(), ali.getId()))
                .isInstanceOf(GameRuleException.class)
                .hasMessageContaining("Kendi sloganına");


    }

    @Test
    @DisplayName("Yeterli oyuncu yoksa oyun başlatılamamalıdır")
    void startGame_shouldRejectWhenNotEnoughPlayers(){
        Room soloRoom = new Room("SOLO");
        soloRoom.addPlayer(new Player("Yalnız"));

        assertThatThrownBy(soloRoom::startGame)
                .isInstanceOf(GameRuleException.class)
                .hasMessageContaining("en az");
    }

}
