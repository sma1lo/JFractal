package org.jfractal;

import javax.swing.Timer;

public class Launcher {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            FractalPanel canvas = FractalWindow.init();

            double randomX = Math.random() * 3.0 - 1.5;
            double randomY = Math.random() * 2.0 - 1.0;

            final double[] coordinates = { randomX, randomY };

            Timer timer = new Timer(30, e -> {
                coordinates[0] += 0.0003;
                coordinates[1] += 0.0001;

                canvas.renderFractal(coordinates[0], coordinates[1]);
            });

            timer.start();
        });
    }
}
