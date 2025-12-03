package model.strategy;

import model.Board;

public class SystematicSearchStrategy implements SearchStrategy {
    private Board targetBoard;
    private int boardSize;
    private int currentX = 0;
    private int currentY = 0;

    @Override
    public void initialize(Board targetBoard) {
        this.targetBoard = targetBoard;
        this.boardSize = targetBoard.getSize();
    }

    @Override
    public boolean makeMove() {
        // Поиск следующей необстрелянной клетки
        while (currentY < boardSize) {
            Board.ShotResult result = targetBoard.shoot(currentX, currentY);
            
            if (result != Board.ShotResult.ALREADY_SHOT && result != Board.ShotResult.INVALID) {
                moveToNextCell();
                return result == Board.ShotResult.HIT || result == Board.ShotResult.SUNK;
            }
            moveToNextCell();
        }
        return false;
    }

    private void moveToNextCell() {
        currentX++;
        if (currentX >= boardSize) {
            currentX = 0;
            currentY++;
        }
    }

    @Override
    public String getName() {
        return "Систематический поиск";
    }
}