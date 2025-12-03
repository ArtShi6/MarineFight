package model.strategy;

import model.Board;

public class RandomSearchStrategy implements SearchStrategy {
    private Board targetBoard;
    private int boardSize;

    @Override
    public void initialize(Board targetBoard) {
        this.targetBoard = targetBoard;
        this.boardSize = targetBoard.getSize();
    }

    @Override
    public boolean makeMove() {
        int attempts = 0;
        while (attempts < boardSize * boardSize) {
            int x = (int) (Math.random() * boardSize);
            int y = (int) (Math.random() * boardSize);
            
            Board.ShotResult result = targetBoard.shoot(x, y);
            if (result != Board.ShotResult.ALREADY_SHOT && result != Board.ShotResult.INVALID) {
                return result == Board.ShotResult.HIT || result == Board.ShotResult.SUNK;
            }
            attempts++;
        }
        return false;
    }

    @Override
    public String getName() {
        return "Случайный поиск";
    }
}