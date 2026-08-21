package org.jfractal;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.Random;
import java.util.stream.IntStream;

public class FractalPanel extends JPanel {

    private BufferedImage image;
    private int[] pixels;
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
            pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
        }

        breath += 0.045;
        cX += Math.sin(breath * 0.7) * 0.0008;
        cY += Math.cos(breath * 0.9) * 0.0006;
        hueShift += 0.003;

        final int maxIter = 70 + (int) (Math.sin(breath) * 15);
        final double currentCX = cX;
        final double currentCY = cY;
        final float currentHueShift = (float) hueShift;

        IntStream.range(0, h).parallel().forEach(j -> {
            double zy0 = (j - h / 2.0) / (0.5 * h);
            int rowOffset = j * w;

            for (int i = 0; i < w; i++) {
                double zx = 1.5 * (i - w / 2.0) / (0.5 * w);
                double zy = zy0;

                int iter = maxIter;
                double zx2 = zx * zx;
                double zy2 = zy * zy;

                while (zx2 + zy2 < 4.0 && iter > 0) {
                    zy = 2.0 * zx * zy + currentCY;
                    zx = zx2 - zy2 + currentCX;
                    zx2 = zx * zx;
                    zy2 = zy * zy;
                    iter--;
                }

                int color;
                if (iter == 0) {
                    color = 0x000000;
                } else {
                    float t = (float) (maxIter - iter) / maxIter;
                    float hue = (t * 3.5f + currentHueShift) % 1.0f;
                    float sat = 0.75f + 0.25f * (float) Math.sin(t * 12);
                    float bri = 0.55f + 0.45f * t;

                    color = Color.HSBtoRGB(hue, sat, bri);
                }

                pixels[rowOffset + i] = color;
            }
        });
        repaint();
    }
}
