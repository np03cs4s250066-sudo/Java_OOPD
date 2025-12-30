package package2;
import package1.NumberUtils;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

public class NumberUtilsTest {

    @Test
    void testEvenNumbers() {
        int[] input = {1, 2, 3, 4, 5, 6};
        List<Integer> expected = Arrays.asList(2, 4, 6);
        assertEquals(expected, NumberUtils.getEvenNumbers(input));
    }
}
