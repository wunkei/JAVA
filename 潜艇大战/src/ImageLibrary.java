import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

public final class ImageLibrary {

    private static final String RESOURCE_FOLDER = "resourse";
    private static final Map<String, BufferedImage> IMAGES = new HashMap<>();

    private ImageLibrary() {
    }

    public static BufferedImage loadImage(String fileName) {
        if (IMAGES.containsKey(fileName)) {
            return IMAGES.get(fileName);
        }
        File imageFile = new File(RESOURCE_FOLDER, fileName);
        try {
            BufferedImage image = ImageIO.read(imageFile);
            IMAGES.put(fileName, image);
            return image;
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to load image: " + imageFile.getPath(), exception);
        }
    }
}

