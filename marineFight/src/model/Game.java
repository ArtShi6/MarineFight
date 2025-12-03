package model;

import model.strategy.SearchStrategy;

public class Game {
    private Board player1Board;
    private Board player2Board;
    private SearchStrategy player1Strategy;
    private SearchStrategy player2Strategy;
    private int currentPlayer;
    private boolean gameOver;
    private int turns;

    public Game(SearchStrategy strategy1, SearchStrategy strategy2) {
        this.player1Board = new Board();
        this.player2Board = new Board();
        this.player1Strategy = strategy1;
        this.player2Strategy = strategy2;
        this.player1Strategy.initialize(player2Board);
        this.player2Strategy.initialize(player1Board);
        this.currentPlayer = 1;
        this.gameOver = false;
        this.turns = 0;
    }

    public void playTurn() {
        if (gameOver) return;

        turns++;
        boolean hit;
        if (currentPlayer == 1) {
            hit = player1Strategy.makeMove();
            if (player2Board.allShipsSunk()) {
                gameOver = true;
            }
        } else {
            hit = player2Strategy.makeMove();
            if (player1Board.allShipsSunk()) {
                gameOver = true;
            }
        }

        // Смена игрока только если не было попадания
        if (!hit && !gameOver) {
            currentPlayer = currentPlayer == 1 ? 2 : 1;
        }
    }

    // Getters
    public Board getPlayer1Board() { return player1Board; }
    public Board getPlayer2Board() { return player2Board; }
    public int getCurrentPlayer() { return currentPlayer; }
    public boolean isGameOver() { return gameOver; }
    public int getTurns() { return turns; }
    
    public int getWinner() {
        if (!gameOver) return 0;
        return player2Board.allShipsSunk() ? 1 : 2;
    }
    
    public String getPlayer1StrategyName() {
        return player1Strategy.getName();
    }
    
    public String getPlayer2StrategyName() {
        return player2Strategy.getName();
    }
}