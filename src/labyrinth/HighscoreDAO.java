/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinth;

/**
 *
 * @author wolfd
 */

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * The HighscoreDAO class manages all interactions with the highscores
 * database used by the Labyrinth game. It handles creating the highscores
 * table if it does not exist, inserting new scores, deleting the weakest
 * scores when the capacity is full, and retrieving the top 10 entries.
 *
 */
public class HighscoreDAO {
    private PreparedStatement insertStatement;
    private PreparedStatement deleteStatement;
    private Connection connection;
    private final int MAX_SCORES = 10;

    /**
     * Constructs a {@code HighscoreDAO}, establishes a connection to the
     * MySQL database, ensures that the highscores table exists, and prepares
     * SQL statements for later use.
     *
     * 
     */
    public HighscoreDAO() {
        try {
            Properties props = new Properties();
            props.put("user", "root");
            props.put("password", "Vuvedra05"); // Consider externalizing!
            props.put("serverTimezone", "UTC");

            String url = "jdbc:mysql://localhost:3306/Labyrinthhighscores";
            connection = DriverManager.getConnection(url, props);

            insertStatement = connection.prepareStatement(
                "INSERT INTO HIGHSCORES (TIMESTAMP, NAME, SOLVED, TIME_MS) VALUES (?, ?, ?, ?)"
            );

            deleteStatement = connection.prepareStatement(
                "DELETE FROM HIGHSCORES WHERE SOLVED = ? AND TIME_MS = ?"
            );

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Retrieves the top 10 highscores ordered by performance.
     * Entries are sorted by:
     *
     * @return a list containing up to 10 highscore entries
     */
    public List<Highscore> top10() {
        List<Highscore> list = new ArrayList<>();

        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(
                "SELECT * FROM HIGHSCORES ORDER BY SOLVED DESC, TIME_MS ASC LIMIT 10"
            );

            while (rs.next()) {
                list.add(new Highscore(
                    rs.getString("NAME"),
                    rs.getInt("SOLVED"),
                    rs.getLong("TIME_MS"),
                    rs.getTimestamp("TIMESTAMP")
                ));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    /**
     * Attempts to save a new highscore entry. If the list already contains the
     * maximum allowed entries, the weakest entry (worst score) is removed if
     * and only if the new entry is better.
     * @param name   player's name
     * @param solved number of puzzles solved
     * @param timeMs completion time in milliseconds
     */
    public void save(String name, int solved, long timeMs) {
        try {
            List<Highscore> scores = top10();

            if (scores.size() >= MAX_SCORES) {
                Highscore weakest = scores.get(scores.size() - 1);

                if (solved < weakest.getSolved())
                    return;
                if (solved == weakest.getSolved() && timeMs > weakest.getTimeMs())
                    return;

                deleteWeakest(weakest);
            }

            insertScore(name, solved, timeMs);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Inserts a new highscore entry into the database.
     *
     * @param name   player's name
     * @param solved number of puzzles solved
     * @param timeMs completion time in milliseconds
     *
     * @throws SQLException if the insert operation fails
     */
    private void insertScore(String name, int solved, long timeMs) throws SQLException {
        insertStatement.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
        insertStatement.setString(2, name);
        insertStatement.setInt(3, solved);
        insertStatement.setLong(4, timeMs);
        insertStatement.executeUpdate();
    }

    /**
     * Deletes a specific highscore entry that has been determined to be the
     * weakest among the stored entries.
     *
     * @param entry the entry to delete
     * @throws SQLException if the delete operation fails
     */
    private void deleteWeakest(Highscore entry) throws SQLException {
        deleteStatement.setInt(1, entry.getSolved());
        deleteStatement.setLong(2, entry.getTimeMs());
        deleteStatement.executeUpdate();
    }
}
