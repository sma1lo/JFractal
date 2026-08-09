package org.jfractal;

import javax.swing.*;

public class FractalWindow {
    public static FractalPanel init() {
        JFrame frame = new JFrame("JFractal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        FractalPanel canvas = new FractalPanel();
        frame.add(canvas);

        frame.setVisible(true);
        return canvas;
    }
}