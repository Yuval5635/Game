package game;

public class GameManager implements Runnable {

    private static GameManager instance;

    public static GameManager getInstance() {
        if (instance == null)
            instance = new GameManager();
        return instance;
    }

    private World world;
    private Player player;

    private GameManager() {
        this.world = new World(null);
        this.player = new Player();
    }

    @Override
    public void run() {
        // TODO: add collision and ground detection
    }
}