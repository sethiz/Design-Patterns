package behavioural.observer;

public class TVScreen implements Observer {
    @Override
    public void updateTemperature(int temperature) {
        System.out.println("Temperature changed on TV to - " + temperature);
    }
}
