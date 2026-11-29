package ai;

import model.*;
import rules.MoveValidator;
import java.util.List;
import java.util.Random;

//Playing only random valid moves 
public class ComputerPlayer {
    private final MoveValidator validator;
    private final Random random = new Random();

    public ComputerPlayer(MoveValidator validator){
        this.validator = validator;
    }
    public Move chooseMove(Board board, Color computerColor){
        List<Move> legalMoves = validator.getLegalMoves(board, computerColor);
        if(legalMoves.isEmpty()) return null;
        return legalMoves.get(random.nextInt(legalMoves.size()));
    }
}
