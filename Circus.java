package abc;
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    // Add building
    // Student Code
    public void addBuilding(Building building) {
    	buildings.add(building);
    }
    // Display building
    // Student Code
    public void displayAllBuildings() {
    	for (int  i = 0; i < buildings.size(); i++) {
    		System.out.println(buildings.get(i));
    	}
    }

    // Add person
    // Student Code
    public void addPerson(Person person) {
    	persons.add(person);
    }

    // Display person
    // Student Code
    public void displayAllPersons() {
    	for (int i = 0; i < persons.size(); i++) {
    		System.out.println(persons.get(i));
    	}
    }

    // Add animal
    // Student Code
    public void addAnimal(Animal animal) {
    	animals.add(animal);
    }
    //get animal
    public List<Animal> getAnimals() {
    	return animals;
    }

    // Display animal using toString() method
    // Student Code
    public void displayAllAnimals() {
    	for (int i = 0; i < animals.size(); i++) {
    		System.out.println(animals.get(i));
    	}
    }

    // Selection sort to sort animals by age
    // Student Code
    public void sortAnimalsByAge() {
    	for (int i = 0; i<animals.size() -1; i++) {
    		int shortIndex =i;
    		
    		for(int j=i+1; j<animals.size(); j++) {
    			if(animals.get(j).getAge()<animals.get(shortIndex).getAge()) {
    				shortIndex=j;
    			}
    		}
    		//swap
    		Animal temp = animals.get(i);
    		animals.set(i, animals.get(shortIndex));
    		animals.set(shortIndex, temp);
    	}
    }

    // Selection sort to sort animals by name
    // Student Code
    public void sortAnimalsByName() {
    	for(int i=0; i<animals.size()-1; i++) {
    		int shortIndex=i;
    		
    		for(int j=i+1; j< animals.size(); j++) {
    			String currentName = animals.get(j).getName();
    			String minName = animals.get(shortIndex).getName();
    			if (currentName != null && minName != null && currentName.compareToIgnoreCase(minName) < 0) {
    				shortIndex = j;
    			}
    		}
    		Animal temp = animals.get(i);
    		animals.set(i, animals.get(shortIndex));
    		animals.set(shortIndex, temp);
    	}
    }

    // Search for an animal by name
    // Student Code
    public Animal searchAnimalByName(String animalsName) {
    	for(int i=0; i<animals.size(); i++) {
    		Animal Animal =  animals.get(i);
    		if (animals.get(i).getName().equalsIgnoreCase(animalsName)) {
    			return animals.get(i);
    		}
    	}
    	return null;
    }

}
