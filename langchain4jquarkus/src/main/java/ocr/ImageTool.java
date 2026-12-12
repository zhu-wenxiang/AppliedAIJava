package ocr;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Base64;

public class ImageTool {

    public static String convertUrl(URI imageURI){

        try {
            try (InputStream in = imageURI.toURL().openStream()) {
                byte[] imageBytes = in.readAllBytes();
                String imageBase64String = Base64.getEncoder().encodeToString(imageBytes);
                return imageBase64String;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
