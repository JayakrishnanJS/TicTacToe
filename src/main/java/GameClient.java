public class GameClient {
    public static void main(String[] args) {
        System.out.println("We will play the game here!");
    }
}
// 1. we need a board, list of players and winning strategies
// 2. we need to create entities.Game obj: start the game
// 3. keep playing the game until the game is IN_PROGRESS state
// 3.1 display the board
// 3.2 makeMove : we will check the winner and update the state
// 4. check the winner/ draw and announce the result