package org.jfractal;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class FractalPanel extends JPanel {

    private BufferedImage image;
    private final Random rnd = new Random();

    private double cX, cY;
    private double hueShift = 0;
    private double breath = 0;

    public FractalPanel() {
        randomizeParameters();
    }

    public void randomizeParameters() {
        cX = -0.8 + rnd.nextDouble() * 1.6;
        cY = -0.7 + rnd.nextDouble() * 1.4;

        if (rnd.nextDouble() < 0.3) {
            cX = rnd.nextDouble() * 2.4 - 1.2;
            cY = rnd.nextDouble() * 2.0 - 1.0;
        }

        hueShift = rnd.nextDouble();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            g.drawImage(image, 0, 0, null);
        }
    }

    public void renderFractal() {
        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;

        if (image == null || image.getWidth() != w || image.getHeight() != h) {
            image = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        }

        breath += 0.015;
        cX += Math.sin(breath * 0.7) * 0.0008;
        cY += Math.cos(breath * 0.9) * 0.0006;
        hueShift += 0.003;

        int maxIter = 70 + (int)(Math.sin(breath) * 15);

        for (int i = 0; i < w; i++) {
            for (int j = 0; j < h; j++) {
                double zx = 1.5 * (i - w / 2.0) / (0.5 * w);
                double zy = (j - h / 2.0) / (0.5 * h);

                int iter = maxIter;
                while (zx * zx + zy * zy < 4.0 && iter > 0) {
                    double tmp = zx * zx - zy * zy + cX;
                    zy = 2.0 * zx * zy + cY;
                    zx = tmp;
                    iter--;
                }

                int color;
                if (iter == 0) {
                    color = 0x000000;
                } else {
                    float t = (float) (maxIter - iter) / maxIter;
                    float hue = (float) ((t * 3.5 + hueShift) % 1.0);
                    float sat = 0.75f + 0.25f * (float) Math.sin(t * 12);
                    float bri = 0.55f + 0.45f * t;

                    color = Color.HSBtoRGB(hue, sat, bri);
                }

                image.setRGB(i, j, color);
            }
        }
        repaint();
    }
}