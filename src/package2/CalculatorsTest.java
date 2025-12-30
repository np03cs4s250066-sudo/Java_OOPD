package package2;
import package1.Calculators;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class CalculatorsTest {

    Calculators calculators;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Before all tests");
    }

    @BeforeEach
    void setUp() {
        calculators = new Calculators();
    }

    @Test
    void testAddition() {
        assertEquals(10, calculators.add(5, 5));
    

    @Test
    void testSubtraction() {
        assertEquals(2, calculators.subtract(5, 3));
    }

    @AfterEach
    void tearDown() {
        System.out.println("Test completed");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("After all tests");
    }
}
