package abc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DayOfWeekJUnitTestStudent {

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
    void testGetDiscount() {
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.001);
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.001);
    }

}
