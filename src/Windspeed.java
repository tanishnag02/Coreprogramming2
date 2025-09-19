public class WindChillCalculator {

    public static double calculateWindChill(double temperature, double windSpeed) {
        // Formula: windChill = 35.74 + 0.6215 * temp + (0.4275*temp - 35.75) * windSpeed^0.16
        return 35.74 + 0.6215 * temperature + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        double temp = 30.0;       // example temperature in Fahrenheit
        double windSpeed = 10.0;  // example wind speed in mph

        double windChill = calculateWindChill(temp, windSpeed);

        System.out.println("Temperature: " + temp + " °F");
        System.out.println("Wind Speed: " + windSpeed + " mph");
        System.out.println("Wind Chill Temperature: " + windChill + " °F");
    }
}
