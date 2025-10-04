package org.kalahgame.Main;

import javax.swing.*;

public class Window extends JFrame {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    public Window(Game game) {
        setTitle("Kalah Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(0, 0, WIDTH, HEIGHT);
        setResizable(false);
        add(game);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
