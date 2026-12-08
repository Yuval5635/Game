package utils;

public class KeyAction {
    private int[] keys;
    private Runnable action;

    public KeyAction(Runnable action, int... keys) {
        this.keys = keys;
        this.action = action;
    }

    public int[] getKeys() {
        return keys;
    }

    public boolean isInKeys(int otherKey) {
        for (int key : keys)
            if (key == otherKey)
                return true;
        return false;
    }

    public void run() {
        action.run();
    }
}
