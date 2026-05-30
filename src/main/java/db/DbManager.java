package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbManager {

    private static final String URL =
        "jdbc:sqlite:dictionary.db";

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(URL);
    }

    public static void initialize() {

        String sql = """
            CREATE TABLE IF NOT EXISTS word(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                word TEXT NOT NULL UNIQUE,
                reading TEXT NOT NULL,
                tags TEXT,
                description TEXT NOT NULL,
                reference_url TEXT,
                created_at TEXT NOT NULL,
                updated_at TEXT NOT NULL
            )
            """;

        try (
            Connection conn = getConnection();
            Statement stmt = conn.createStatement()
        ) {

            stmt.execute(sql);

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}