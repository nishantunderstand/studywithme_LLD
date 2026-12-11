package Design.Design_TicTacToe_Scaler.model;

import java.util.List;

public class Board {
    private int size;
    private List<List<Cell>> cells;

    public Board(int size) {
        this.size = size;
    }
}
