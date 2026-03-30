import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Ship {

    private static final int MOVE_SPEED = 6;
    private static final int ANIMATION_DELAY = 12;

    private final BufferedImage[] frames;
    private final int yPosition;
    private final int panelWidth;

    private int frameCounter;
    private int activeFrameIndex;
    private int xPosition;

    public Ship(int startX, int yPosition, int panelWidth) {
        this.yPosition = yPosition;
        this.panelWidth = panelWidth;
        this.frames = new BufferedImage[]{
            ImageLibrary.loadImage("ship0.png"),
            ImageLibrary.loadImage("ship1.png")
        };
        this.xPosition = startX;
    }

    public void moveLeft() {
        xPosition = Math.max(0, xPosition - MOVE_SPEED);
    }

    public void moveRight() {
        int maximumX = panelWidth - getWidth();
        xPosition = Math.min(maximumX, xPosition + MOVE_SPEED);
    }

    public void tickAnimation() {
        frameCounter++;
        if (frameCounter >= ANIMATION_DELAY) {
            activeFrameIndex = (activeFrameIndex + 1) % frames.length;
            frameCounter = 0;
        }
    }

    public void draw(Graphics2D graphics) {
        graphics.drawImage(frames[activeFrameIndex], xPosition, yPosition, null);
    }

    public Rectangle getHitBox() {
        return new Rectangle(xPosition, yPosition, getWidth(), getHeight());
    }

    public int getX() {
        return xPosition;
    }

    public int getY() {
        return yPosition;
    }

    public int getWidth() {
        return frames[activeFrameIndex].getWidth();
    }

    public int getHeight() {
        return frames[activeFrameIndex].getHeight();
    }
}

