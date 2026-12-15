package Design.Design_TicTacToe_Scaler.strategy;

import Design.Design_TicTacToe_Scaler.model.Board;
import Design.Design_TicTacToe_Scaler.model.Move;
import Design.Design_TicTacToe_Scaler.model.player.Player;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RowWinningStrategy implements WinningStrategy{

    private final List<Map<Player,Integer>> lookupTable;
    private final int boardSize;

    public RowWinningStrategy(List<Map<Player, Integer>> lookupTable, int boardSize) {
        this.boardSize = boardSize;
        this.lookupTable = new ArrayList<>();
        for(int i=0;i<boardSize;i++){
            lookupTable.add(new HashMap<>());
        }
    }

    @Override
    public boolean checkWinner(Move move, Board board) {
        int row = move.getCell().getRow();
        Player player = move.getPlayer();
        Map<Player,Integer> rowMap = lookupTable.get(row);
        int currentCount  = rowMap.getOrDefault(player,0);
        rowMap.put(player,currentCount+1);
        return currentCount+1==boardSize;
    }
}
