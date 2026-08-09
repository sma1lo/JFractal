package org.jfractal;

import javax.swing.*;

public class Launcher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FractalPanel canvas = FractalWindow.init();

            Timer changeTimer = new Timer(9000 + (int)(Math.random() * 4000), e -> {
                canvas.randomizeParameters();
            });
            changeTimer.start();

            Timer renderTimer = new Timer(28, e -> canvas.renderFractal());
            renderTimer.start();
        });
    }
}