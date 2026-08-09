package org.jfractal;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class FractalPanel extends JPanel{
        private BufferedImage image;

        public FractalPanel() {
            image = new BufferedImage(Config.WIDTH, Config.HEIGHT, BufferedImage.TYPE_INT_RGB);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (image != null) {
                g.drawImage(image, 0, 0, null);
            }
        }

        public void renderFractal(double firstRandNum, double secondRandNum) {
            double x;
            double y;
            double z;
            double cX = firstRandNum;
            double cY = secondRandNum;
            int maxIterations = 300;
            for (int i = 0; i < Config.WIDTH; i++) {
                for (int j = 0; j < Config.HEIGHT; j++) {
                    double zx = 1.5 * (i - Config.WIDTH / 2.0) / (0.5 * Config.WIDTH);
                    double zy = (j - Config.HEIGHT / 2.0) / (0.5 * Config.HEIGHT);

                    int iter = maxIterations;
                    while (zx * zx + zy * zy < 4.0 && iter > 0) {
                        double tmp = zx * zx - zy * zy + cX;
                        zy = 2.0 * zx * zy + cY;
                        zx = tmp;
                        iter--;
                    }

                    int color = 0;
                    if (iter > 0) {
                        color = Color.HSBtoRGB((maxIterations - iter) / 100f, 1f, 1f);
                    }

                    image.setRGB(i, j, color);
                }
            }
            repaint();
        }
}
