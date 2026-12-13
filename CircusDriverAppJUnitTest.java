package abc;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    //testAddBird() 
    //Student Code
    void testAddBird() {
        Bird bird = new Bird("Small", 2, "Colibri", "Green");
        circus.addAnimal(bird);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Small", animals.get(0).getName());
    } 

    @Test
    //testDisplayAnimals() 
    //Student Code
    void testDisplayAnimals() {
        Dog dog = new Dog("Short", 1, "Dog", "Black");
        Bird bird = new Bird("Small", 2, "Colibri", "Green");
        circus.addAnimal(dog);
        circus.addAnimal(bird);
        circus.displayAllAnimals();
        List<Animal> animals = circus.getAnimals();
        assertEquals(2, animals.size());
    }    

    @Test
    //testSortAnimalsByAge() 
    //Student Code
    void testSortAnimalByAge() {
    	Dog dog = new Dog("Buddy", 7, "Labrador", "Brown");
    	Bird bird = new Bird("Small", 2, "Colibri", "Green");
    	circus.addAnimal(dog);
    	circus.addAnimal(bird);
    	
    	circus.sortAnimalsByAge();
    	List<Animal> animals=circus.getAnimals();
    	assertEquals(2, animals.get(0).getAge());
    	assertEquals(7, animals.get(1).getAge());
    }

    @Test
    //testSortAnimalsByName()
    //Student Code
    void testSortAnimalsByName() {
    	Dog dog = new Dog("Buddy", 7, "Labrador", "Brown");
    	Bird bird = new Bird("Small", 2, "Colibri", "Green");
    	circus.addAnimal(dog);
    	circus.addAnimal(bird);
    	
    	circus.sortAnimalsByName();
    	List<Animal> animals=circus.getAnimals();
    	assertEquals("Buddy", animals.get(0).getName());
    	assertEquals("Small", animals.get(1).getName());
    }
    
    @Test
    //testSearchAnimalByName() 
    //Student Code
    void testSearchAnimalByName() {
    	Dog dog = new Dog("Buddy", 7, "Labrador", "Brown");
    	Bird bird = new Bird("Small", 2, "Colibri", "Green");
    	circus.addAnimal(dog);
    	circus.addAnimal(bird);
    	
    	assertEquals("Small", circus.searchAnimalByName("Small").getName());
    }

     @Test
    //testAddAndDisplayTickets() 
    //Student Code
     void testAddAndDisplayTickets() {
     	assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.001);
     	assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.001);
     } 

}



