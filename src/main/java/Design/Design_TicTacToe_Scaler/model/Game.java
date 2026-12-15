package Design.Design_TicTacToe_Scaler.model;

import Design.Design_TicTacToe_Scaler.model.enums.GameState;
import Design.Design_TicTacToe_Scaler.model.player.Player;
import Design.Design_TicTacToe_Scaler.strategy.WinningStrategy;
import java.util.ArrayList;
import java.util.List;

// 1.
public class Game {
    private Board board;
    private List<Player> players;
    private List<Move> moves;
    private Player winner;
    private int currentPlayer;
    private GameState gameState;
    private List<WinningStrategy> winningStrategies;

    // Private Constuctor
    private Game(int boardSize,
                List<Player> players,
                List<WinningStrategy> winningStrategies) {
        this.board = new Board(boardSize);
        this.players = players;
        this.moves = new ArrayList<>();
        this.currentPlayer = 0;
        this.gameState = GameState.IN_PROGRESS;
        this.winningStrategies = winningStrategies;
    }

    // Builder Design Pattern
    public static Builder getBuilder(){
        return new Builder();
    }

    public static class Builder{
        private int boardSize;
        private List<Player> players;
        private List<WinningStrategy> winningStrategies;

        public Builder setBoardSize(int boardSize) {
            this.boardSize = boardSize;
            return this;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder setWinningStrategies(List<WinningStrategy> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }

        // validate Method
        public Game build(){
            validate(); //
            return new Game(boardSize,players,winningStrategies);  //  👈👈👈👈👈
        }
        public void validate(){
            if(boardSize>15 || boardSize<3){
                throw new IllegalArgumentException("Board Size should be in range ");
            }
            if(players.size()>= boardSize || players.size()<2){
                throw new IllegalArgumentException("No Of Player Cannot Exceed");
            }
        }
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(int currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public List<WinningStrategy> getWinningStrategies() {
        return winningStrategies;
    }

    public void setWinningStrategies(List<WinningStrategy> winningStrategies) {
        this.winningStrategies = winningStrategies;
    }
}

