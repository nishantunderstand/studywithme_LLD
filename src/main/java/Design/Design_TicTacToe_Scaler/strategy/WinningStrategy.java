package Design.Design_TicTacToe_Scaler.strategy;


import Design.Design_TicTacToe_Scaler.model.Board;
import Design.Design_TicTacToe_Scaler.model.Move;

// 6
public interface WinningStrategy {
    boolean checkWinner(Move move, Board board);
}
