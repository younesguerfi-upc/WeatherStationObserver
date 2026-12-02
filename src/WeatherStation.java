
import java.util.ArrayList;
import java.util.List;

public class WeatherStation {

    private double temperature;
    private double humidity;
    private double pressure;

    private final List<Observer> observers = new ArrayList<>();

    public void subscribe(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update(temperature, humidity, pressure);
        }
    }

    public void setMeasurements(double temperature,
                                double humidity,
                                double pressure) {

        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;

        notifyObservers();
    }
}
