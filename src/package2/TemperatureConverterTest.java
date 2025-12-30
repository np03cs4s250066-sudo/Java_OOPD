package package2;
import package1.TemperatureConverter;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class TemperatureConverterTest {
    @Test
    void testCelsiusToFahrenheit() {
        assertEquals(98.6, TemperatureConverter.celsiusToFahrenheit(37), 0.1);
    }

    @Test
    void testFahrenheitToCelsius() {
        assertEquals(37, TemperatureConverter.fahrenheitToCelsius(98.6), 0.1);
    }
}