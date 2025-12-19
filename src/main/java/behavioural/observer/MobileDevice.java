package behavioural.observer;

public class MobileDevice implements Observer {
    @Override
    public void updateTemperature(int temperature) {
        System.out.println("Temperature changed on Mobile Device to - " + temperature);
    }
}
