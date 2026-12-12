package Design.Design_TicTacToe_Scaler.model.player;

import Design.Design_TicTacToe_Scaler.model.Symbol;
import Design.Design_TicTacToe_Scaler.model.enums.PlayerType;

public class HumanPlayer extends Player{

    public HumanPlayer(String name, int playerId, Symbol symbol) {
        super(name, playerId, symbol, PlayerType.HUMAN);
    }
}
