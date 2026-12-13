package abc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DogJUnitTestStudent {
	private Dog dog;

	@BeforeEach
	void setUp() {
		dog = new Dog("Tango", 1, "Labrador", "Black");
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testAgeAndAge() {
		assertEquals("Tango", dog.getName());
		assertEquals(1, dog.getAge());
	}
	@Test
	void testClone() {
		Dog clonedDog = dog.clone();
		assertEquals(dog, clonedDog);
		assertEquals(dog, clonedDog);
	}
	@Test
	void testEquals() {
		Dog sameDog = new Dog("Tango", 1, "Labrador", "Black");
		Dog differentDog = new Dog("Tanguito", 2, "Bernedoodle", "White and Grey");
		assertEquals(dog, sameDog);
		assertNotEquals(dog, differentDog);
	}
	@Test
	void testToString() {
		String expected = "Name: Tango" + "\nAge: 1" + "\nspecies: Labrador" + "\ncolor: Black";
		assertEquals(expected, dog.toString());
	}

}
