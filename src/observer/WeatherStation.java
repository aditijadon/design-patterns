package observer;

import observer.observer.CurrentConditionsDisplay;
import observer.subject.WeatherData;

public class WeatherStation {
    static void main(String[] args) {
        WeatherData weatherData = new WeatherData();
        weatherData.setMeasurements(80, 65, 30.4f);
        weatherData.setMeasurements(82, 70, 29.2f);
        weatherData.setMeasurements(78, 90, 29.2f);
    }
}
