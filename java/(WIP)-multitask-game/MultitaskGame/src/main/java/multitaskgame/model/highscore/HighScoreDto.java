package multitaskgame.model.highscore;

import java.time.LocalDateTime;


public record HighScoreDto(int rank, String name, long score, LocalDateTime createdAt) {

}
