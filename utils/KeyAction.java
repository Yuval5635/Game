package utils;

public class KeyAction {
    private char key;
    private Runnable action;

    public KeyAction(char key, Runnable action) {
        this.key = key;
        this.action = action;
    }

    public char getKey() {
        return key;
    }

    public void run() {
        action.run();
    }
}
