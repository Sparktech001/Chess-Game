package rules;

import model.*;

public class GameStatus {
    private final MoveValidator validator = new MoveValidator();

    public String getStatus(GameState game){
        Board board = game.getBoard();
        Color turn = game.getCurrentTurn();

        if(validator.isCheckmate(board, turn)){
            String winner = turn == Color.WHITE ? "Black" : "White";
            return "CHECKMATE - " + winner + " wins!";
        }
        if(validator.isStalemate(board, turn)){
            return "DRAW - STEALMATE";
        }
        if (validator.isCheckmate(board, turn)){
            return (turn == Color.WHITE ? "White" : "Black" ) + "is in CHECK!";
        }
        return turn == Color.WHITE ? "White's Turn" : "Black's Turn";
    }
    public boolean isGameOver(GameState game){
        Board board = game.getBoard();
        Color turn = game.getCurrentTurn();
        return validator.isCheckmate(board, turn) || validator.isCheckmate(board, turn);
    }
}
