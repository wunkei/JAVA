import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Submarine {

    private static final int MIN_SPEED = 2;
    private static final int MAX_SPEED = 5;
    private static final Random RANDOM = new Random();

    public enum Direction {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT
    }

    private final Direction direction;
    private final BufferedImage image;
    private final int panelWidth;

    private int xPosition;
    private final int yPosition;
    private final int moveSpeed;

    public Submarine(int panelWidth, int surfaceY, int panelHeight) {
        this.panelWidth = panelWidth;
        this.image = chooseImage();
        this.direction = RANDOM.nextBoolean() ? Direction.LEFT_TO_RIGHT : Direction.RIGHT_TO_LEFT;
        this.moveSpeed = RANDOM.nextInt(MAX_SPEED - MIN_SPEED + 1) + MIN_SPEED;
        int underwaterStart = surfaceY + 40;
        int underwaterEnd = panelHeight - image.getHeight() - 10;
        this.yPosition = randomRange(underwaterStart, underwaterEnd);
        this.xPosition = direction == Direction.LEFT_TO_RIGHT ? -image.getWidth() : panelWidth;
    }

    private BufferedImage chooseImage() {
        BufferedImage[] options = new BufferedImage[]{
            ImageLibrary.loadImage("q1.png"),
            ImageLibrary.loadImage("q2.png"),
            ImageLibrary.loadImage("r1.png"),
            ImageLibrary.loadImage("h2.png")
        };
        return options[RANDOM.nextInt(options.length)];
    }

    private int randomRange(int startInclusive, int endInclusive) {
        if (endInclusive <= startInclusive) {
            return startInclusive;
        }
        return RANDOM.nextInt(endInclusive - startInclusive + 1) + startInclusive;
    }

    public void updatePosition() {
        if (direction == Direction.LEFT_TO_RIGHT) {
            xPosition += moveSpeed;
        } else {
            xPosition -= moveSpeed;
        }
    }

    public void draw(Graphics2D graphics) {
        graphics.drawImage(image, xPosition, yPosition, null);
    }

    public Rectangle getHitBox() {
        return new Rectangle(xPosition, yPosition, image.getWidth(), image.getHeight());
    }

    public boolean isOutOfBounds() {
        return xPosition < -image.getWidth() - 10 || xPosition > panelWidth + 10;
    }

    public int getX() {
        return xPosition;
    }

    public int getY() {
        return yPosition;
    }

    public int getWidth() {
        return image.getWidth();
    }

    public int getHeight() {
        return image.getHeight();
    }
}

