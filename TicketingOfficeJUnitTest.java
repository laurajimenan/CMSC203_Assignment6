package abc;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice ticketingOffice;

    @BeforeEach
	//setUp()
        //Student Code
    void setUp() {
    	ticketingOffice = new TicketingOffice("Red", 3.23, 15.0);
    }

    @Test
	//testConstructor()
        //Student Code
    void testConstructor() {
    	assertEquals("Red", ticketingOffice.getColor(), "Initial color is not correct.");
    	assertEquals(3.23, ticketingOffice.getLength(), "Initial length is not correct.");
    	assertEquals(15.0, ticketingOffice.getWidth(), "Initial width is not correct.");
    	assertEquals("Ticketing Office", ticketingOffice.getBuildingType(), "Initial building type is not correct.");
    }
    
    @Test
	//testSetSize()
        //Student Code
    void testSetSize() {
    	ticketingOffice.setSize(03.15, 15.03);
    	assertEquals(03.15, ticketingOffice.getLength(), 0.001, "Initial length is incorrect.");
    	assertEquals(15.03, ticketingOffice.getWidth(), 0.001, "Initial width is incorrect.");
    }
	
	@Test
	//testSetColor()
        //Student Code
    void testSetColor() {
    	ticketingOffice.setColor("Green");
    	assertEquals("Green", ticketingOffice.getColor(), "Initial color is incorrect.");
    }

    @Test
	//testSetBuildingType()
        //Student Code
    void testSetBuildingType() {
    	ticketingOffice.setBuildingType("Big arena");
    	assertEquals("Big arena", ticketingOffice.getBuildingType(), "Initial building type is incorrect.");
    }
     
    @Test
	//testToString()	
        //Student Code
    void testToString() {
    	assertEquals("Building type: Ticketing Office" + "\nColor: Red" + "\nLength: 3.23" + "\nWidth: 15.0", ticketingOffice.toString());
    }
    
	
}
