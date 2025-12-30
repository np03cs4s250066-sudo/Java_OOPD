package package2;
import package1.calculator;

	import static org.junit.jupiter.api.Assertions.*;
	import org.junit.jupiter.api.Test;

	public class calculatorTest {

	    @Test
	    void testAddition() {
	        calculator calc = new calculator();
	        assertEquals(5, calc.add(2, 3));
	    }
	}