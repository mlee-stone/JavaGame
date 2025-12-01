package Entity;

import Game.GamePanel;
import Game.InputHandling;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Player extends BaseEntity {

    GamePanel gp;
    InputHandling kb;

    private BufferedImage[] walkRightFrames;
    private BufferedImage[] walkLeftFrames;
    private BufferedImage[] idleRightFrames;
    private BufferedImage[] idleLeftFrames;
    private int frameDelay = 10;
    private int frameCounter = 0;

    // character movement flags
    private boolean movingUp;
    private boolean movingDown;
    private boolean movingLeft;
    private boolean movingRight;

    private int currentDirection;
    private int lastDirection;
    private int frameIndex;
    private BufferedImage currentFrame;

    public Player() {
        super();
        addingSpriteFrames();

        // this.gp = gp;
        // this.kb = kb;
    }

    public void addingSpriteFrames() {
        try {
            walkRightFrames = new BufferedImage[]{
                    ImageIO.read(new File("Assets/playerSprite/spritesWalkRight_1.png")),
                    ImageIO.read(new File("Assets/playerSprite/spritesWalkRight_2.png"))
            };

            walkLeftFrames = new BufferedImage[]{
                    ImageIO.read(new File("Assets/playerSprite/spritesWalkLeft_1.png")),
                    ImageIO.read(new File("Assets/playerSprite/spritesWalkLeft_2.png"))
            };

            idleRightFrames = new BufferedImage[]{
                    ImageIO.read(new File("Assets/playerSprite/spritesIdleRight_1.png")),
                    ImageIO.read(new File("Assets/playerSprite/spritesIdleRight_2.png"))
            };

            idleLeftFrames = new BufferedImage[]{
                    ImageIO.read(new File("Assets/playerSprite/spritesIdleLeft_1.png")),
                    ImageIO.read(new File("Assets/playerSprite/spritesIdleLeft_2.png"))
            };
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setDefaultValues(int x, int y) {
        setCoordinates(x, y);
        setSpeed(10);
    }

    public void update() {
        boolean isMoving = false;

        if (movingUp) {
            moveUp();
            isMoving = true;
        } else if (movingDown) {
            moveDown();
            isMoving = true;
        } else if (movingLeft) {
            moveLeft();
            currentDirection = 1;
            lastDirection = 1;
            isMoving = true;
        } else if (movingRight) {
            moveRight();
            currentDirection = 2;
            lastDirection = 2;
            isMoving = true;
        }

        if (!isMoving) {
            currentDirection = lastDirection;
            setIdle();
        }
        frameCounter++;
        if(frameCounter >= frameDelay) {
            frameCounter = 0;
            frameIndex = (frameIndex + 1) % 2;
        }


    }

    public void draw(Graphics2D g2d) {
        // Decide which sprite frame to use
        if (movingLeft) {
            currentFrame = walkLeftFrames[frameIndex];
            lastDirection = 1;
        } else if (movingRight) {
            currentFrame = walkRightFrames[frameIndex];
            lastDirection = 2;
        } else if (movingUp || movingDown) {
            if (lastDirection == 1) {
                currentFrame = walkLeftFrames[frameIndex];
            } else if (lastDirection == 2) {
                currentFrame = walkRightFrames[frameIndex];
            }
        } else {
            // idle state
            if (lastDirection == 1) {
                currentFrame = idleLeftFrames[frameIndex];
            } else if (lastDirection == 2) {
                currentFrame = idleRightFrames[frameIndex];
            }
        }

        // Draw sprite frame or fallback rectangle
        if (currentFrame != null) {
            g2d.drawImage(currentFrame, getXCoord(), getYCoord(), null);
        } else {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(getXCoord(), getYCoord(), 48, 48);
        }
    }

    /* movement flag setters */

    // getters / setters
    public void setMovingUp(boolean movingUp) {
        this.movingUp = movingUp;
    }

    public void setMovingDown(boolean movingDown) {
        this.movingDown = movingDown;
    }

    public void setMovingLeft(boolean movingLeft) {
        this.movingLeft = movingLeft;
    }

    public void setMovingRight(boolean movingRight) {
        this.movingRight = movingRight;
    }

    public void moveUp() {
        setCoordinates(getXCoord(), getYCoord() - getSpeed());
    }

    public void moveDown() {
        setCoordinates(getXCoord(), getYCoord() + getSpeed());
    }

    public void moveLeft() {
        setCoordinates(getXCoord() - getSpeed(), getYCoord());
        currentDirection = 1;
        lastDirection = 1;
    }

    public void moveRight() {
        setCoordinates(getXCoord() + getSpeed(), getYCoord());
        currentDirection = 2;
        lastDirection = 2;
    }

    public void setIdle() {
        currentDirection = 0;
    }

}