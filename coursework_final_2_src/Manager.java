package coursework_final_2;

import java.sql.*;
import java.util.ArrayList;

/**
 * Handles database connectivity and CRUD operations for Competitors.
 * Uses JDBC to connect to the MySQL database 'CompetitionDB'.
 * @author Samip Regmi
 * @version 1.0
 */
public class Manager {
    // UPDATE THESE CREDENTIALS IF NEEDED
    private static final String URL = "jdbc:mysql://localhost:3306/CompetitionDB";
    private static final String USER = "root"; 
    private static final String PASS = "samip@admin"; 

    /**
     * Establishes a connection to the MySQL database.
     * @return A Connection object.
     * @throws SQLException If the connection fails.
     */
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /**
     * Saves a competitor's details to the 'Competitors' table.
     * @param c The SAMCompetitor object to save.
     */
    public static void saveCompetitor(SAMCompetitor c) {
        String query = "INSERT INTO Competitors (competitorID, firstName, lastName, level, age, score1, score2, score3, score4, score5) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, c.getCompetitorID());
            pstmt.setString(2, c.getName().getFirstName());
            pstmt.setString(3, c.getName().getLastName());
            pstmt.setString(4, c.getLevel());
            pstmt.setInt(5, c.getAge());
            
            int[] s = c.getScoreArray();
            for(int i=0; i<5; i++) {
                pstmt.setInt(6+i, s[i]);
            }
            
            pstmt.executeUpdate();
            System.out.println("Saved to DB successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads all competitors from the 'Competitors' table.
     * @return An ArrayList containing all SAMCompetitor objects found in the DB.
     */
    public static ArrayList<SAMCompetitor> loadCompetitors() {
        ArrayList<SAMCompetitor> list = new ArrayList<>();
        String query = "SELECT * FROM Competitors";
        
        try (Connection conn = connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                int id = rs.getInt("competitorID");
                Name name = new Name(rs.getString("firstName"), rs.getString("lastName"));
                String level = rs.getString("level");
                int age = rs.getInt("age");
                int[] scores = {
                    rs.getInt("score1"), rs.getInt("score2"), rs.getInt("score3"),
                    rs.getInt("score4"), rs.getInt("score5")
                };
                list.add(new SAMCompetitor(id, name, level, age, scores));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}