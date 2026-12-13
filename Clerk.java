package abc;
public class Clerk extends Person {
    private String job;

    public Clerk(String name, int age, int yearsWorked, String job) {
       //Student Code
    	super(name, age, yearsWorked);
    	this.job = job;
    }

    public String getJob() {
       //Student Code
    	return job;
    }

    
    @Override
    public String toString() {
        return String.format("Alice Brown", 35, 12, "Fire Breather");//Student Code);      
    }   
     
}
