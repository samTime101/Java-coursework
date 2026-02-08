package coursework_final_2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Tests for the {@link SAMCompetitor} class.
 * Checks overall score calculation and full details output.
 * @author Samip Regmi
 * @version 1.0
 */
class SAMCompetitorTest {

    /**
     * Tests if overall score is calculated correctly.
     */
    @Test
    void testOverallScoreLogic() {
        int[] scores = {1, 2, 3, 4, 5};
        SAMCompetitor c = new SAMCompetitor(100, new Name("Test", "Logic"), "Beginner", 20, scores);
        assertEquals(3.0, c.getOverallScore(), 0.01);
    }

    /**
     * Tests if full details string contains correct information.
     */
    @Test
    void testFullDetailsString() {
        int[] scores = {5, 5, 5, 5, 5};
        SAMCompetitor c = new SAMCompetitor(200, new Name("Super", "Man"), "Advanced", 22, scores);
        String details = c.getFullDetails();

        assertTrue(details.contains("Super Man"));
        assertTrue(details.contains("Advanced"));
        assertTrue(details.contains("200"));
        assertTrue(details.contains("5.0"));
    }
}
