package abc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketingOfficeJUnitTestStudent {

    private TicketingOffice ticketingOffice;

    @BeforeEach
	//setUp()
        //Student Code
    void setUp() {
    	ticketingOffice = new TicketingOffice("Brown", 3.23, 15.0);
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
    	assertEquals("Building type: Ticketing Office" + "\nColor: Brown" + "\nLength: 3.23" + "\nWidth: 15.0", ticketingOffice.toString());
    }

}
