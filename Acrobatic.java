package abc;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Acrobatic extends Person {
    private String job;

    public Acrobatic(String name, int age, int yearsWorked, String job) {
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
        return "Name: " + getName() + "\nAge: " + getAge() + "\nYears Worked: " + getYearsWorked() + "\nJob: " + job;//Student Code); 
    }   
  
}
