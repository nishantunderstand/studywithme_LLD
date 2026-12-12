package Design.Design_TicTacToe_Scaler;

import Design.Design_TicTacToe_Scaler.controller.GameController;
import Design.Design_TicTacToe_Scaler.model.Symbol;
import Design.Design_TicTacToe_Scaler.model.player.HumanPlayer;
import Design.Design_TicTacToe_Scaler.model.player.Player;
import Design.Design_TicTacToe_Scaler.strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) {
        int boardSize = 3;
        List<Player> players = List.of(
                new HumanPlayer("Aman",111,new Symbol('X',"Cross")),
                new HumanPlayer("Amanika ",222,new Symbol('O',"Naught"))
        );
        List<WinningStrategy> winningStrategies = new ArrayList<>();


        // You need a Controller to Access it.
        // You cannot directly create it.
        GameController gameController = new GameController();
        gameController.startGame(boardSize,players,winningStrategies);


        System.out.println("ALL GOOD");
    }
}
