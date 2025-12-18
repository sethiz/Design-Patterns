package behavioural.strategy;

public class WirelessKeyboard implements Keyboard {
    @Override
    public void type(String str) {
        System.out.println("Bluetooth typing.. " + str);
    }
}
