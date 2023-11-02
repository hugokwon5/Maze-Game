import board.Board;
import enemy.Enemy;
import MainCharacter.MainCharacter;
import java.util.ArrayList;
import java.util.List;

public class Game {
    public Board board;
    public State GameState;
    public MainCharacter character;
    public List<Enemy> enemies;

    public Game(){
    }
    
    public void startGame(){
        board = new Board();

        GameState = new State();
        character = new MainCharacter();
        enemies = new ArrayList<>();

    }

    public void endGame(){

    }

    public void updateGame(){

    }
    
}
