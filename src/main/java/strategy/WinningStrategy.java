package strategy;

import entities.Move;
import entities.Board;

public interface WinningStrategy {
    boolean checkWinner(Board board, Move move);
}
