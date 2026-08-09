package org.jfractal;

import javax.swing.*;

public class FractalWindow {
    public static FractalPanel init() {
        JFrame frame = new JFrame("JFractal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(Config.WIDTH, Config.HEIGHT);
        frame.setLocationRelativeTo(null);

        FractalPanel canvas = new FractalPanel();
        frame.add(canvas);

        frame.setVisible(true);
        return canvas;
    }
}