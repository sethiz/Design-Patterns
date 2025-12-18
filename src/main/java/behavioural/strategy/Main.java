package behavioural.strategy;

public class Main {
    public static void main(String[] args) {
        Keyboard keyboard = new WiredKeyboard();
        Computer computer = new Computer(keyboard);
        computer.useKeyboard("abc");
        computer.setKeyboard(new WirelessKeyboard());
        computer.useKeyboard("abc");
    }
}
