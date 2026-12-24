package org.kalahgame.game.pit;

import org.kalahgame.ui.KalahPanel;

import java.util.ArrayList;
import java.util.List;

public class HouseList extends Pit {
    private final List<House> houses;

    public HouseList(int numHouses, int numSeeds) {
        super(0);
        this.houses = new ArrayList<>();

        initalise(numHouses, numSeeds);
    }

    public void initalise(int numHouses, int numSeeds) {
        for (int i = 0; i < numHouses; i++) {
            houses.set(i, new House(numSeeds, i));
        }
    }

    @Override
    public void render(KalahPanel panel, int row, int col) {

    }
}
