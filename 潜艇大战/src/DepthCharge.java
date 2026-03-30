import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class DepthCharge {

    private static final int FALL_SPEED = 5;

    private final BufferedImage image;
    private int xPosition;
    private int yPosition;

    public DepthCharge(int startX, int startY) {
        this.image = ImageLibrary.loadImage("boom.png");
        this.xPosition = startX - image.getWidth() / 2;
        this.yPosition = startY;
    }

    public void updatePosition() {
        yPosition += FALL_SPEED;
    }

    public void draw(Graphics2D graphics) {
        graphics.drawImage(image, xPosition, yPosition, null);
    }

    public Rectangle getHitBox() {
        return new Rectangle(xPosition, yPosition, image.getWidth(), image.getHeight());
    }

    public boolean isOutOfBounds(int panelHeight) {
        return yPosition > panelHeight;
    }
}

