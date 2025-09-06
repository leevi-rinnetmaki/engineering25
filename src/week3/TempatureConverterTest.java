package week3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TempatureConverterTest {

    @Test
    void testFahrenheitToCelsius() {
        assertEquals(0.0, TemperatureConverter.fahrenheitToCelsius(32), 0.1);
        assertEquals(100.0, TemperatureConverter.fahrenheitToCelsius(212), 0.1);
        assertEquals(-40.0, TemperatureConverter.fahrenheitToCelsius(-40), 0.1);
    }

    @Test
    void celsiusToFahrenheit() {
        assertEquals(32, TemperatureConverter.celsiusToFahrenheit(0), 0.1);
        assertEquals(212, TemperatureConverter.celsiusToFahrenheit(100), 0.1);
        assertEquals(-40, TemperatureConverter.celsiusToFahrenheit(-40), 0.1);
    }

    @org.junit.jupiter.api.Test
    void isExtremeTemperature() {
        assertTrue(TemperatureConverter.isExtremeTemperature(300));
        assertFalse(TemperatureConverter.isExtremeTemperature(10));
    }
}