package org.kalahgame;

import org.kalahgame.Game.KalahGame;
import org.kalahgame.UI.KalahPanel;

public class Kalah {

    private final KalahGame game;
    private final KalahPanel panel;
    private GameThread thread;

    public Kalah() {
        game = new KalahGame();
        panel = new KalahPanel();
    }

    public void run() {
        start();
        while (thread.isRunning()) {
            game.run(panel, thread);
            panel.run(game, thread);
        }
    }

    public void start() {
        thread = new GameThread(this);
        thread.start();
    }

    public void stop() {
        thread.stop();
    }
}
