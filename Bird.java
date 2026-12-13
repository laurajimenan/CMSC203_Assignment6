package abc;
import java.util.Objects;

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
        //Student Code
    public void move() {
    	System.out.println(name + " likes to sing beautiful bird-songs.");
    }
    
    @Override
	//makeSound()
        //Student Code
    public void makeSound() {
    	System.out.println(name + " makes different sounds!");
    	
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
    Bird other = (Bird) obj;
    return age == other.age && Objects.equals(name,  other.name) && Objects.equals(species,  other.species) && Objects.equals(color, other.color);
        //Student Code
    }
    @Override
	//toString()   
        //Student Code
    public String toString() {
    	return "Name: " + name + "\nAge: " + age + "\nspecies: " + species + "\ncolor: " + color;
    }
  
}
