package entities;

import enums.GameState;
import strategy.WinningStrategy;

import java.util.List;

public class Game {
    private Board board;
    private List<Player> player;
    private GameState gameState;
    private Player winner;
    private int nextPlayerIndex;
    private List<WinningStrategy> winningStrategies;
    private List<Move> moves;
}
