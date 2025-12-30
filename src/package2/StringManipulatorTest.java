package package2;
import package1.StringManipulator;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StringManipulatorTest {

    @Test
    void testAllMethods() {
        StringManipulator sm = new StringManipulator();

        assertAll(
            () -> assertEquals("cba", sm.reverse("abc")),
            () -> assertEquals("HELLO", sm.toUpperCase("hello")),
            () -> assertTrue(sm.isPalindrome("madam")),
            () -> assertEquals(2, sm.countVowels("hello"))
        );
    }
}
