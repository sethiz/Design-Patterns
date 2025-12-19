package behavioural.observer;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        Observer tv = new TVScreen();
        Observer mobile = new MobileDevice();
        weatherStation.addObserver(tv);
        weatherStation.addObserver(mobile);
        weatherStation.setTemperature(50);
        System.out.println();
        weatherStation.setTemperature(100);
    }
}
