package coursework_final_2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Tests for the {@link CompetitorList} class.
 * This test class verifies core functionalities of the CompetitorList system,
 * including adding competitors, retrieving competitors by ID, and identifying
 * the top performer based on overall score.
 * @author Samip Regmi
 * @version 1.0
 */
class CompetitorListTest {

    /**
     * Generates a unique competitor ID that does not already exist in the list.
     * 
     * It checks all current competitors and returns an ID greater than
     * the maximum existing ID.
     *
     * @param list the competitor list to check against
     * @return a unique competitor ID
     */
    private int generateUniqueId(CompetitorList list) {
        int maxId = 199;
        for (SAMCompetitor c : list.getAllCompetitors()) {
            if (c.getCompetitorID() > maxId) {
                maxId = c.getCompetitorID();
            }
        }
        return maxId + 1;
    }

    /**
     * Tests whether a competitor can be successfully added to the list
     * and retrieved using their ID.
     * 
     * Verifies:
     * - List size increases after adding
     * - Competitor can be found by ID
     * - Correct data is stored
     */
    @Test
    void testAddAndFindCompetitor() {
        CompetitorList list = new CompetitorList();
        int initialSize = list.getAllCompetitors().size();
        int testId = generateUniqueId(list);

        int[] scores = {5, 5, 5, 5, 5};
        SAMCompetitor newComp = new SAMCompetitor(
                testId,
                new Name("Integration", "TestUser"),
                "Beginner",
                25,
                scores
        );

        list.addCompetitor(newComp);

        assertEquals(initialSize + 1,
                list.getAllCompetitors().size(),
                "List size should increase by 1");

        SAMCompetitor found = list.findById(testId);
        assertNotNull(found, "Should find the newly added competitor");
        assertEquals("Integration", found.getName().getFirstName());

        System.out.println("CompetitorListTest: Added user with ID " + testId);
    }

    /**
     * Tests the getTopPerformer() method.
     * 
     * Verifies:
     * - Returns null if list is empty
     * - Returns a valid competitor if list has entries
     * - Overall score is within valid range
     */
    @Test
    void testGetTopPerformer() {
        CompetitorList list = new CompetitorList();
        SAMCompetitor top = list.getTopPerformer();

        if (list.getAllCompetitors().isEmpty()) {
            assertNull(top);
        } else {
            assertNotNull(top);
            assertTrue(top.getOverallScore() >= 0 && top.getOverallScore() <= 5);
        }
    }
}
