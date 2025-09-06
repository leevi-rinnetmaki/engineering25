package week3;

public class TemperatureConverter {

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32d)*(5d/9d);
    }

    public static double celsiusToFahrenheit(double celsius) {
        return celsius*(9d/5d)+32;
    }

    public static boolean isExtremeTemperature(double celsius) {
        if(celsius < -40d || celsius > 50d) {
            return true;
        }else return false;
    }
}
