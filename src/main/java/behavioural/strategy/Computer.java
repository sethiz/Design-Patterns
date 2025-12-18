package behavioural.strategy;

public class Computer {
    private Keyboard keyboard;

    public Computer(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public void useKeyboard(String str) {
        keyboard.type(str);
    }

    public void setKeyboard(Keyboard keyboard){
        this.keyboard = keyboard;
    }
}