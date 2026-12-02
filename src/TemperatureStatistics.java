
public class TemperatureStatistics implements Observer {

    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;
    private double sum = 0;
    private int count = 0;

    @Override
    public void update(double temperature,
                       double humidity,
                       double pressure) {

        min = Math.min(min, temperature);
        max = Math.max(max, temperature);

        sum += temperature;
        count++;

        double average = sum / count;

        System.out.println("Temperature statistics:");
        System.out.printf("Minimum: %.2f °C%n", min);
        System.out.printf("Maximum: %.2f °C%n", max);
        System.out.printf("Average: %.2f °C%n", average);
        System.out.println("Measurements: " + count);
    }
}
