package org.kalahgame.UI;

import javax.swing.*;

public class Window extends JFrame {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    public Window(KalahPanel kalahPanel) {
        setTitle("Kalah Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(0, 0, WIDTH, HEIGHT);
        setResizable(false);
        add(kalahPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
