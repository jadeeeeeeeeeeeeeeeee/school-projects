package multitaskgame.model.highscore;

import java.time.LocalDateTime;


public record HighScore(String name, long score, LocalDateTime createdAt) {

}
