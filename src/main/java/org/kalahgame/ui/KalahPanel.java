package org.kalahgame.ui;

import org.kalahgame.game.KalahGame;
import org.kalahgame.GameThread;

import javax.swing.*;
import java.awt.*;

public class KalahPanel extends JPanel {

    public KalahPanel() {
        setPreferredSize(new Dimension(Window.WIDTH, Window.HEIGHT));
        setDoubleBuffered(true);

        new Window(this);
    }

    public void run(KalahGame game, GameThread thread) {

    }

}
