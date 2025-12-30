package package2;
import package1.LibraryService;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class LibraryServiceTest {

    static LibraryService library;

    @BeforeAll
    static void setUp() {
        library = new LibraryService();
    }

    @Test
    void testAddAndSearchBook() {
        library.addBook("Java Programming");
        assertTrue(library.searchBook("Java Programming"));
    }

    @AfterAll
    static void tearDown() {
        System.out.println("Library tests completed");
    }
}
