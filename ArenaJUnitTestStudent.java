package abc;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArenaJUnitTestStudent {

    private Arena arena;

    @BeforeEach
	//setUp()
        //Student Code
    void setUp() {
    	arena = new Arena("Solid", 3.23, 15.0);
    }

    @Test
	//testConstructor()
        //Student Code
    void testConstructor() {
    	assertEquals("Solid", arena.getColor(), "Initial color is not correct.");
    	assertEquals(3.23, arena.getLength(), "Initial length is not correct.");
    	assertEquals(15.0, arena.getWidth(), "Initial width is not correct.");
    	assertEquals("Arena", arena.getBuildingType(), "Initial building type is not correct.");
    }
    
    @Test
	//testSetSize()
        //Student Code
    void testSetSize() {
    	arena.setSize(03.15, 15.03);
    	assertEquals(03.15, arena.getLength(), 0.001, "Initial length is incorrect.");
    	assertEquals(15.03, arena.getWidth(), 0.001, "Initial width is incorrect.");
    }
	
	@Test
	//testSetColor()
        //Student Code
    void testSetColor() {
    	arena.setColor("Green");
    	assertEquals("Green", arena.getColor(), "Initial color is incorrect.");
    }

    @Test
	//testSetBuildingType()
        //Student Code
    void testSetBuildingType() {
    	arena.setBuildingType("Big arena");
    	assertEquals("Big arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }
     
    @Test
	//testToString()	
        //Student Code
    void testToString() {
    	assertEquals("Building type: Arena" + "\nColor: Solid" + "\nLength: 3.23" + "\nWidth: 15.0", arena.toString());
    }
    
	
}
