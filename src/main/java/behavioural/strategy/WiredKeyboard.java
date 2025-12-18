package behavioural.strategy;

public class WiredKeyboard implements Keyboard {
    @Override
    public void type(String str) {
        System.out.println("Low Latency typing.. " + str);
    }
}
