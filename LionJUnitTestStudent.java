package abc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LionJUnitTestStudent {
	private Lion lion;

	@BeforeEach
	void setUp() {
		lion = new Lion("Runner", 7, "White Leon", "White");
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testAgeAndAge() {
		assertEquals("Runner", lion.getName());
		assertEquals(7, lion.getAge());
	}
	@Test
	void testEquals() {
		Lion sameLion = new Lion("Runner", 7, "White Leon", "White");
		Lion differentLion = new Lion("Tanguito", 2, "A", "White and Grey");
		assertEquals(lion, sameLion);
		assertNotEquals(lion, differentLion);
	}
	@Test
	void testToString() {
		String expected = "Name: Runner" + "\nAge: 7" + "\nspecies: White Leon" + "\ncolor: White";
		assertEquals(expected, lion.toString());
	}

}
