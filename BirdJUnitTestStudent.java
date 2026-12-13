package abc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BirdJUnitTestStudent {
	private Bird bird;

	@BeforeEach
	void setUp() {
		bird = new Bird("Fly", 1, "Colibri", "Green");
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testAgeAndAge() {
		assertEquals("Fly", bird.getName());
		assertEquals(1, bird.getAge());
	}
	@Test
	void testEquals() {
		Bird sameBird = new Bird("Fly", 1, "Colibri", "Green");
		Bird differentBird = new Bird("Thomas", 2, "Woody Woodpecker", "Black and Red");
		assertEquals(bird, sameBird);
		assertNotEquals(bird, differentBird);
	}
	@Test
	void testToString() {
		String expected = "Name: Fly" + "\nAge: 1" + "\nspecies: Colibri" + "\ncolor: Green";
		assertEquals(expected, bird.toString());
	}

}
