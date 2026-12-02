
public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        // Create the weather station
        WeatherStation station = new WeatherStation();

        // Create the observers
        CurrentConditionsDisplay display =
                new CurrentConditionsDisplay();

        TemperatureAlert alert =
                new TemperatureAlert();

        // Subscribe both observers
        station.subscribe(display);
        station.subscribe(alert);

        // First manual measurement
        System.out.println("--- First measurement ---");
        station.setMeasurements(24.5, 65.0, 1013.2);

        // Second manual measurement
        System.out.println("\n--- Second measurement ---");
        station.setMeasurements(32.4, 52.0, 1008.7);

        // Unsubscribe the display
        station.unsubscribe(display);

        // Third manual measurement
        System.out.println("\n--- Third measurement ---");
        station.setMeasurements(35.2, 48.0, 1005.3);

        // Automatic weather measurements
        System.out.println("\n--- Automatic measurements ---");

        // Subscribe the display again
        station.subscribe(display);

        // Create the weather data generator
        WeatherDataGenerator generator =
                new WeatherDataGenerator();

        // Generate measurements every second
        while (true) {

            double[] values = generator.getValues();

            station.setMeasurements(
                    values[0],
                    values[1],
                    values[2]
            );

            System.out.println();

            Thread.sleep(1000);
        }
    }
}
