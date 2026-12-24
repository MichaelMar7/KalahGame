package org.kalahgame.game.pit;

import org.kalahgame.ui.KalahPanel;

public class House extends Pit {
    private final int houseId;

    public House(int seeds, int houseId) {
        super(seeds);
        this.houseId = houseId;
    }

    public int getHouseId() {
        return houseId;
    }

    @Override
    public void render(KalahPanel panel, int row, int col) {

    }
}
