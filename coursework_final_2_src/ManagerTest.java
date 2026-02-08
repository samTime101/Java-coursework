package coursework_final_2;

import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Tests for {@link Manager} class.
 * Checks database connection and saving competitor to DB.
 * @author Samip Regmi
 * @version 1.0
 */
class ManagerTest {

    /**
     * Tests if database connection works.
     */
    @Test
    void testConnection() {
        try {
            Connection conn = Manager.connect();
            assertNotNull(conn, "Connection should not be null");
            assertFalse(conn.isClosed(), "Connection should be open");
            conn.close();
        } catch (SQLException e) {
            fail("DB Connection failed: " + e.getMessage());
        }
    }

    /**
     * Tests if competitor is saved to database correctly.
     */
    @Test
    void testSaveCompetitorDirectly() {
        ArrayList<SAMCompetitor> current = Manager.loadCompetitors();

        int maxId = 199;
        for (SAMCompetitor c : current) {
            if (c.getCompetitorID() > maxId) maxId = c.getCompetitorID();
        }

        int uniqueId = maxId + 1;
        int[] scores = {1, 1, 1, 1, 1};
        SAMCompetitor c = new SAMCompetitor(uniqueId, new Name("Direct", "Save"), "Advanced", 30, scores);
        Manager.saveCompetitor(c);
        ArrayList<SAMCompetitor> reloaded = Manager.loadCompetitors();
        boolean found = false;

        for (SAMCompetitor comp : reloaded) {
            if (comp.getCompetitorID() == uniqueId) {
                found = true;
                assertEquals("Direct", comp.getName().getFirstName());
                break;
            }
        }

        assertTrue(found, "Manager should have saved the competitor to the DB");
        System.out.println("ManagerTest: Direct save used ID " + uniqueId);
    }
}
