package util;

import java.awt.*;
import java.net.URL;
import javax.swing.*;

/** Full-area gym photo background with a dark readability overlay. */
public class ImageBackgroundPanel extends JPanel {
    private final Image image;
    private final float imageOpacity;
    private final float overlayOpacity;

    public ImageBackgroundPanel(String resourcePath, LayoutManager layout,
            float imageOpacity, float overlayOpacity) {
        super(layout);
        this.imageOpacity = Math.max(0f, Math.min(1f, imageOpacity));
        this.overlayOpacity = Math.max(0f, Math.min(1f, overlayOpacity));
        URL url = ImageBackgroundPanel.class.getResource(resourcePath);
        image = url == null ? null : new ImageIcon(url).getImage();
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.setColor(UITheme.BG);
        g.fillRect(0, 0, getWidth(), getHeight());
        if (image != null && image.getWidth(this) > 0 && image.getHeight(this) > 0) {
            double scale = Math.max((double) getWidth() / image.getWidth(this),
                    (double) getHeight() / image.getHeight(this));
            int w = (int) Math.ceil(image.getWidth(this) * scale), h = (int) Math.ceil(image.getHeight(this) * scale);
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, imageOpacity));
            g.drawImage(image, (getWidth() - w) / 2, (getHeight() - h) / 2, w, h, this);
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, overlayOpacity));
            g.setColor(new Color(10, 13, 17));
            g.fillRect(0, 0, getWidth(), getHeight());
            // Subtle dark gradient creates a premium gym-app atmosphere without reducing
            // text contrast.
            g.setComposite(AlphaComposite.SrcOver);
            g.setPaint(new GradientPaint(0, 0, new Color(8, 11, 15, 100), 0, getHeight(), new Color(8, 11, 15, 185)));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        g.dispose();
        super.paintComponent(graphics);
    }
}
