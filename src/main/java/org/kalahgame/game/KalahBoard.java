package org.kalahgame.game;

import org.kalahgame.game.pit.HouseList;
import org.kalahgame.game.pit.StoreList;

public class KalahBoard {
    private final HouseList houses;
    private final StoreList stores;

    public KalahBoard(int numHouses, int initialSeeds, int numPlayers) {
        this.houses = new HouseList(numHouses, initialSeeds);
        this.stores = new StoreList(numPlayers);
    }

    public KalahBoard(KalahBoard board) {
        this.houses = board.houses;
        this.stores = board.stores;
    }
}
