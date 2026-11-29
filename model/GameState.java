package model;

public class GameState {
    private final Board board;
    private Color currentTurn;

    public GameState(){
        board = new Board();
        currentTurn = Color.WHITE;
    }
    public Board getBoard(){
        return board;
    }
    public Color getCurrentTurn(){
        return currentTurn;
    }
    public void switchTurn(){
        currentTurn = currentTurn == Color.WHITE ? Color.BLACK : Color.WHITE;
    }
    public void reset(){
        board.reset();
        currentTurn = Color.WHITE;
    }
}
