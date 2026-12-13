package abc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AcrobaticJUnitTestStudent {

    @Test
    public void testConstructorAndInheritedGetters() {
        // Create an instance of Acrobatic
        Acrobatic acrobatic = new Acrobatic("Ronald Almes", 38, 9, "Tumbler");

        // Test inherited fields and getters
        //Student Code
    }

    @Test
    public void testToString() {
        Acrobatic acrobatic = new Acrobatic("Sophia Braun", 39, 15, "Hand Balancer");
        // Expected output 
        String expected = "Name: Sophia Braun\nAge: 39\nYears Worked: 15\nJob: Hand Balancer";
        assertEquals(expected, acrobatic.toString());
    }

}
