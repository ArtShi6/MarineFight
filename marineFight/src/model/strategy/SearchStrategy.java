package model.strategy;

import model.Board;

public interface SearchStrategy {
    void initialize(Board targetBoard);
    boolean makeMove();
    String getName();
}