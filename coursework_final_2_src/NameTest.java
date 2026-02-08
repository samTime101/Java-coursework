package coursework_final_2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Tests for {@link Name} class.
 * Checks if first name and last name combine correctly.
 * @author Samip Regmi
 * @version 1.0
 */
class NameTest {

    /**
     * Tests full name concatenation.
     */
    @Test
    void testNameConcatenation() {
        Name n = new Name("Samip", "Regmi");
        assertEquals("Samip Regmi", n.getFullName());
    }
}
