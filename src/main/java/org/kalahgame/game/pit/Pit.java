package org.kalahgame.game.pit;

import org.kalahgame.ui.KalahPanel;

public abstract class Pit {
    protected int seeds;

    public Pit(int seeds) {
        this.seeds = seeds;
    }

    public int getSeeds() {
        return seeds;
    }

    public String getSeedsString() {
        if (seeds < 10) {
            return " " + seeds;
        }
        return String.valueOf(seeds);
    }

    public void addSeeds(int seeds) {
        this.seeds += seeds;
    }

    public int removeSeeds() {
        int numSeeds = seeds;
        seeds = 0;
        return numSeeds;
    }

    public abstract void render(KalahPanel panel, int row, int col);
}
