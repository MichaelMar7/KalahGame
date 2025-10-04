package org.kalahgame.Main;

import javax.swing.*;
import java.awt.*;

public class Game extends JPanel {

    private GameThread thread;

    public Game() {
        setPreferredSize(new Dimension(Window.WIDTH, Window.HEIGHT));
        setDoubleBuffered(true);

        new Window(this);
    }

    public void start() {
        thread = new GameThread(this);
        thread.start();
    }

    public void stop() {
        thread.stop();
    }

}
