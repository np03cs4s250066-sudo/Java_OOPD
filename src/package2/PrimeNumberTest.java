package package2;
import package1.PrimeNumber;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PrimeNumberTest {

    @Test
    void testPrimeNumber() {
        assertTrue(PrimeNumber.isPrime(7));
        assertFalse(PrimeNumber.isPrime(4));
    }
}
