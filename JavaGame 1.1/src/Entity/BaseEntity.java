package Entity;

import java.awt.*;
import java.awt.image.BufferedImage;


public abstract class BaseEntity {
    // object position
    private int x;
    private int y;

    // object speed
    private int speed;

    // object animation
    protected BufferedImage[] animationFrames;
    private int currentFrame;
    private int frameCounter;
    private int frameDelay;

    public BaseEntity () {
        // object position
        this.x = 100;
        this.y = 100;

        // object speed
        this.speed = 5;

        // object animation
        this.frameCounter = 0;
        this.currentFrame = 0;
        this.frameDelay = 10;
        this.animationFrames = null;
    }

    public void setCoordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setDefaultValues(int x, int y) {
        this.x = x;
        this.y = y;
        setSpeed(4);
    }


    /* allows every entity to update themselves independently */
    public abstract void update();

    public void draw(Graphics g) {

    }

    // getter / setter methods
    public void setXCoord(int x) {
        this.x = x;
    }
    public void setYCoord(int y) {
        this.y = y;
    }
    public int getXCoord() {
        return x;
    }
    public int getYCoord() {
        return y;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public int getSpeed() {
        return speed;
    }


}