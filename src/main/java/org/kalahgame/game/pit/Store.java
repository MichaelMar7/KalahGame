package org.kalahgame.game.pit;

import org.kalahgame.ui.KalahPanel;

public class Store extends Pit {
    private final int playerId;

    public Store(int playerId) {
        super(0);
        this.playerId = playerId;
    }

    public int getPlayerId() {
        return playerId;
    }

    @Override
    public void render(KalahPanel panel, int row, int col) {

    }
}
