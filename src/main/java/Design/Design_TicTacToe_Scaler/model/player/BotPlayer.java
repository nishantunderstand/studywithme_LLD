package Design.Design_TicTacToe_Scaler.model.player;

import Design.Design_TicTacToe_Scaler.model.Symbol;
import Design.Design_TicTacToe_Scaler.model.enums.PlayerType;

public class BotPlayer extends Player{
    public BotPlayer(String name, int playerId, Symbol symbol) {
        super(name, playerId, symbol, PlayerType.BOT);
    }
}
