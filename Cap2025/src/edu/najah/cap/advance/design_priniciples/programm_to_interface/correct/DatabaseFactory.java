package edu.najah.cap.advance.design_priniciples.programm_to_interface.correct;

public class DatabaseFactory {

    public static Database getDatabase(DatabaseType type) {
        return switch (type) {
            case MYSQL -> new MySQLDatabase();
            case POSTGRES -> new PostgressDatabase();
            case MY_CUSTOM -> new MyCustomMySQL();
        };
    }
}
