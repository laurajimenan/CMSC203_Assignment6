package abc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HorseJUnitTestStudent {
	private Horse horse;

	@BeforeEach
	void setUp() {
		horse = new Horse("Runner", 7, "Altai", "Black");
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testAgeAndAge() {
		assertEquals("Runner", horse.getName());
		assertEquals(7, horse.getAge());
	}
	@Test
	void testEquals() {
		Horse sameHorse = new Horse("Runner", 7, "Altai", "Black");
		Horse differentHorse = new Horse("Tanguito", 2, "A", "White and Grey");
		assertEquals(horse, sameHorse);
		assertNotEquals(horse, differentHorse);
	}
	@Test
	void testToString() {
		String expected = "Name: Runner" + "\nAge: 7" + "\nspecies: Altai" + "\ncolor: Black";
		assertEquals(expected, horse.toString());
	}

}
