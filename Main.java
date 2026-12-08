import game.GameManager;
import utils.ThreadManager;

class Main {

    public static void main(String[] args) {
        ThreadManager.getInstance().addTask(GameManager.getInstance());
        while (true) {
            ThreadManager.getInstance().run();
        }
    }

}