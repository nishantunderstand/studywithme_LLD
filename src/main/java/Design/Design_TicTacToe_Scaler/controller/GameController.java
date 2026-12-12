package Design.Design_TicTacToe_Scaler.controller;

import Design.Design_TicTacToe_Scaler.model.Game;
import Design.Design_TicTacToe_Scaler.model.player.Player;
import Design.Design_TicTacToe_Scaler.strategy.WinningStrategy;

import java.util.List;

public class GameController {
    // POSTMAPPING
    public Game startGame(int boardSize,
                          List<Player> players,
                          List<WinningStrategy> winningStrategies){
        return Game.getBuilder()
                .setBoardSize(boardSize)
                .setPlayers(players)
                .setWinningStrategies(winningStrategies)
                .build();

    }
}
