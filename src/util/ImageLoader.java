package util;

import java.awt.*;
import java.net.URL;
import javax.swing.*;

/**
 * Membaca gambar dari folder assets agar gambar dapat digunakan ulang oleh GUI.
 */
public final class ImageLoader {
    private ImageLoader() {
    }

    public static ImageIcon load(String path, int width, int height) {
        URL resource = ImageLoader.class.getResource(path);
        if (resource == null)
            return null;
        Image image = new ImageIcon(resource).getImage()
                .getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(image);
    }
}
