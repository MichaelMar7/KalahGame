package org.kalahgame.game.pit;

import org.kalahgame.ui.KalahPanel;

import java.util.ArrayList;
import java.util.List;

public class StoreList extends Pit {
    private final List<Store> stores;

    public StoreList(int numPlayers) {
        super(0);
        this.stores = new ArrayList<>();
        initalise(numPlayers);
    }

    public void initalise(int numPlayers) {
        for (int i = 0; i < numPlayers; i++) {
            stores.set(i, new Store(i));
        }
    }

    @Override
    public void render(KalahPanel panel, int row, int col) {

    }
}
