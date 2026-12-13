package multitaskgame.model.highscore;

import java.util.List;

public interface HighScoreRepository {
    
    void save(HighScore highScore) throws StorageException;
    
    List<HighScore> findTop(int limit) throws StorageException;
    
    void deleteAll() throws StorageException;
    
}
