package strategy;

import entities.Board;
import entities.Move;

public interface BotPlayingStrategy {
    Move makeMove(Board board);
}
