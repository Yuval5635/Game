package utils;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class KeyHandler implements KeyListener {

    private ArrayList<KeyAction> keyActionsPressed;
    private ArrayList<KeyAction> keyActionsReleased;
    private ArrayList<KeyAction> keyActionsTyped;
    private ArrayList<KeyAction> keyActionsHeld;

    private static KeyHandler instance;

    public static KeyHandler getInstance() {
        if (instance == null)
            instance = new KeyHandler();
        return instance;
    }

    private KeyHandler() {
        keyActionsPressed = new ArrayList<KeyAction>();
        keyActionsReleased = new ArrayList<KeyAction>();
        keyActionsTyped = new ArrayList<KeyAction>();
        keyActionsHeld = new ArrayList<KeyAction>();
    }

    public void addPressed(KeyAction keyAction) {
        add(keyActionsPressed, keyAction);
    }

    public void removePressed(int key) {
        remove(keyActionsPressed, key);
    }

    public void addReleased(KeyAction keyAction) {
        add(keyActionsReleased, keyAction);
    }

    public void removeReleased(int key) {
        remove(keyActionsReleased, key);
    }

    public void addTyped(KeyAction keyAction) {
        add(keyActionsTyped, keyAction);
    }

    public void removeTyped(int key) {
        remove(keyActionsTyped, key);
    }

    public void addHeld(KeyAction keyAction) {
        add(keyActionsHeld, keyAction);
    }

    public void removeHeld(int key) {
        remove(keyActionsHeld, key);
    }

    private void add(ArrayList<KeyAction> arrayList, KeyAction keyAction) {
        arrayList.add(keyAction);
    }

    private void remove(ArrayList<KeyAction> arrayList, int key) {
        arrayList.removeIf(k -> k.isInKeys(key));
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        for (KeyAction keyAction : keyActionsPressed) {
            if (keyAction.isInKeys(code))
                keyAction.run();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        for (KeyAction keyAction : keyActionsReleased) {
            if (keyAction.isInKeys(code))
                keyAction.run();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        int code = e.getKeyCode();

        for (KeyAction keyAction : keyActionsTyped) {
            if (keyAction.isInKeys(code))
                keyAction.run();
        }
    }

}
