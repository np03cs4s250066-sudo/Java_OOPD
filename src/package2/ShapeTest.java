package package2;
import package1.Shape;
import package1.Circle;
import package1.RectangleShape;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ShapeTest {

    @Test
    void testShapes() {
        Shape circle = new Circle(3);
        Shape rectangle = new RectangleShape(4, 5);

        assertEquals(28.27, circle.area(), 0.1);
        assertEquals(20, rectangle.area());
    }
}
