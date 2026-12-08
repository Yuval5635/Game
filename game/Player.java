package game;

import java.awt.event.KeyEvent;

import utils.KeyAction;
import utils.KeyHandler;
import utils.geometry.Translation;

public class Player {

    private Translation pos;
    private Translation vel;
    private Translation step;
    private Translation accel;

    private Translation standingSize;
    private Translation crouchingSize;
    private Translation size;

    private boolean isCrouching;
    private boolean isOnGround;

    public Player() {
        this(new Translation(0, 0), new Translation(1.7, 0.4), new Translation(1, 0.6));
    }

    public Player(Translation pos, Translation standingSize, Translation crouchingSize) {
        this.pos = pos;
        this.vel = new Translation(0, 0);
        this.accel = new Translation(0, 0);

        this.standingSize = standingSize;
        this.crouchingSize = crouchingSize;
        this.size = this.standingSize;

        this.isCrouching = false;
        this.isOnGround = true;

        KeyHandler.getInstance().addHeld(new KeyAction(() -> jump(), KeyEvent.VK_SPACE, KeyEvent.VK_W, KeyEvent.VK_UP));
        KeyHandler.getInstance().addHeld(new KeyAction(() -> setStep(new Translation(0, -PlayerConstants.SPEED)),
                KeyEvent.VK_A, KeyEvent.VK_LEFT));
        KeyHandler.getInstance().addHeld(new KeyAction(() -> setStep(new Translation(0, PlayerConstants.SPEED)),
                KeyEvent.VK_D, KeyEvent.VK_RIGHT));

        KeyHandler.getInstance().addPressed(new KeyAction(() -> flipIsCrouching(), KeyEvent.VK_SHIFT));
    }

    public Translation getPos() {
        return pos;
    }

    public Translation getSize() {
        return size;
    }

    private void move() {
        this.pos = this.pos.plus(this.step);
    }

    private void flipIsCrouching() {
        if (this.isCrouching) {
            this.isCrouching = false;
            this.size = this.standingSize;
        }
        this.isCrouching = true;
        this.size = this.crouchingSize;
    }

    public void jump() {
        this.vel = this.vel.plus(new Translation(PlayerConstants.JUMP_POWER, 0));
        this.isOnGround = false;
        this.accel = PlayerConstants.GRAVITY;
    }

    public void update() {
        if (isCrouching)
            this.step = this.step.divide(PlayerConstants.SPEED).mult(PlayerConstants.CROUCHING_SPEED);

        this.step = this.step.plus(this.vel); // TODO: add time * vel
        move();
        if (isOnGround) {
            this.vel = new Translation(0, 0);
        } else {
            this.vel = vel.mult(PlayerConstants.FRICTION_WITH_AIR).plus(this.accel); // TODO: add time * accel
        }
        this.step = new Translation(0, 0);
    }

    public void setStep(Translation step) {
        this.step = this.step.plus(step);
    }
}
