package multitaskgame.model.highscore;


public class StorageException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * @param message mi nem sikerült, emberi nyelven
     * @param cause az eredeti kivétel (pl. SQLException)
     */
    public StorageException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
