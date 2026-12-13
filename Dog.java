package abc;
import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
        //Student Code
    public void move() {
    	System.out.println(name + " loves to do tricks like sit and giving a paw.");
    }
    @Override
	//makeSound()
        //Student Code
    public void makeSound() {
    	System.out.println(name + " meow!!");
    	
    }

    @Override
	//getName()
        //Student Code
    public String getName() {
    	return name;
    }
	
    @Override
	//getAge()
        //Student Code
    public int getAge() {
    	return age;
    }

    @Override
	//clone()
        //Student Code
    public Dog clone() {
    	return new Dog(name, age, species, color);
    }

    @Override
	//equals()
    public boolean equals(Object obj) {
	// Check for reference equality
    if (this == obj) {
        return true;
    }
	// Check for null or different class
    if (obj == null || getClass() != obj.getClass()) {
    	return false;
    }
	// Compare fields for logical equality
        //Student Code
    Dog other = (Dog) obj;
    return age == other.age && Objects.equals(name,  other.name) && Objects.equals(species,  other.species) && Objects.equals(color, other.color);
        //Student Code
    }
    @Override
	//toString()
    public String toString() {
    	return "Name: " + name + "\nAge: " + age + "\nspecies: " + species + "\ncolor: " + color;
    }
    
}    
