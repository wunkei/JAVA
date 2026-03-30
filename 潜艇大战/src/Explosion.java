import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Explosion {

    private static final int FRAME_DELAY = 6;

    private final BufferedImage[] frames;
    private final int xPosition;
    private final int yPosition;

    private int frameIndex;
    private int frameCounter;

    public Explosion(int centerX, int centerY) {
        frames = new BufferedImage[]{
            ImageLibrary.loadImage("b.png"),
            ImageLibrary.loadImage("b1.png"),
            ImageLibrary.loadImage("b2.png")
        };
        xPosition = centerX - frames[0].getWidth() / 2;
        yPosition = centerY - frames[0].getHeight() / 2;
    }

    public void updateAnimation() {
        frameCounter++;
        if (frameCounter >= FRAME_DELAY) {
            frameIndex++;
            frameCounter = 0;
        }
    }

    public void draw(Graphics2D graphics) {
        if (frameIndex < frames.length) {
            graphics.drawImage(frames[frameIndex], xPosition, yPosition, null);
        }
    }

    public boolean isFinished() {
        return frameIndex >= frames.length;
    }
}

