package util;

import java.awt.*;
import java.net.URL;
import javax.swing.*;

/**
 * Banner bergambar dengan opacity rendah dan lapisan terang agar tulisan tetap
 * terbaca.
 */
// Inheritance (Pewarisan): ImageBanner merupakan turunan JPanel untuk dipakai
// ulang pada beberapa halaman.
public class ImageBanner extends JPanel {
    private final Image image;
    private final String title;
    private final String subtitle;

    public ImageBanner(String resourcePath, String title, String subtitle, int height) {
        this.title = title;
        this.subtitle = subtitle;
        URL resource = ImageBanner.class.getResource(resourcePath);
        this.image = resource == null ? null : new ImageIcon(resource).getImage();
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        setPreferredSize(new Dimension(600, height));
        setMinimumSize(new Dimension(200, height));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 23));
        titleLabel.setForeground(UITheme.ACCENT);
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(UITheme.TEXT);
        add(titleLabel);
        add(Box.createVerticalStrut(5));
        add(subtitleLabel);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.setColor(UITheme.BG);
        g.fillRect(0, 0, getWidth(), getHeight());
        if (image != null) {
            double scale = Math.max((double) getWidth() / image.getWidth(this),
                    (double) getHeight() / image.getHeight(this));
            int w = (int) (image.getWidth(this) * scale);
            int h = (int) (image.getHeight(this) * scale);
            int x = (getWidth() - w) / 2;
            int y = (getHeight() - h) / 2;
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.78f));
            g.drawImage(image, x, y, w, h, this);
            // Overlay gelap menjaga kontras teks terang di atas foto.
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.56f));
            g.setColor(new Color(10, 13, 17));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        g.setComposite(AlphaComposite.SrcOver);
        g.setColor(new Color(UITheme.ACCENT.getRed(), UITheme.ACCENT.getGreen(), UITheme.ACCENT.getBlue(), 100));
        g.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
        g.dispose();
        super.paintComponent(graphics);
    }
}
