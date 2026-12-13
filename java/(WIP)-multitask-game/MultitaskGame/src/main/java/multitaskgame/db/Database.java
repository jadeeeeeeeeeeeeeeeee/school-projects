package multitaskgame.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public final class Database {
    
    public static final String URL = "jdbc:sqlite:multitaskgame.db";
    public static final String USER = null;
    public static final String PASSWORD = null;
    
    private Database() {
    }
    
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
