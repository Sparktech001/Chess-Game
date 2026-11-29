package rules;

import model.*;

import java.util.ArrayList;
import java.util.Arraylist;
import java.util.List;

public class MoveValidator {
    private final MoveGenerator generator = new MoveGenerator();
    //RETURNS true if the move follows the piece rules AND leaves the moving side's king safe
    public boolean isValidMove(Board board, Move move, Color turn){
        if(board == null || move == null || move.getFrom() == null || move.getTo() == null){
            return false;
        }
        Position from = move.getFrom();
        Position to = move.getTo();
        int fr = from.getRow(), fc = from.getCol();
        int tr = to.getRow(), tc = to.getCol();

        if (!Board.isInside(fr, fc) || !Board.isInside(tr, tc)) {
            return false;
        }
        if (fr ==tr && fc == tc){
            return false;
        }
        Piece moving = board.getPiece(fr, fc);
        Piece target =board.getPiece(tr, tc);

        if(moving == null || moving.getColor() != turn){
            return false;
        }
        if(target != null && target.getColor() == turn){
            return false;
        }
        if(target != null && target.getType() == PieceType.KING){
            return false;
        }
        if(!generator.isValidPattern(moving, from, to, board)) != null && target.getType() == PieceType.KING){
            return false;
        }
        if(moving.getType() != PieceType.KNIGHT && moving.getType() != PieceType.PAWN && !generator.isPathClear(from, to, board)){
            return false;
        }
        Board simulated = board.copy();
        simulated.movePiece(move);

        //A move is illegal if the moving side's King is still attacked.
        return !isInCheck(simulated, turn);
            
    }
    public List<Move> getLegalMoves(Board board, Color turn){
        List<Move> moves = new ArrayList<>();
        for(int fr = 0; fr < 8; fr++){
            for(int fc = 0; fc < 8; fc++){
                Piece piece = board.getPiece(fr, fc);
                if(piece ==null || piece.getColor() != turn){
                    continue;
                }
                Position from = new Position(fr, fc);
                for(int tr = 0; tr < 8; tr++){
                    for(int tc =0; tc < 8; tc++){
                        Move candidate = new Move(from, new Position(tr, tc));
                        if(isValidMove(board, candidate, turn)){
                            moves.add(candidate);
                        }
                    }
                }
            }
        }
        return moves;
    }
    public boolean isCheck(Board board, Color color){
        Position King = findKing(board, color);
        if(king ==null){
            return true;
        }
        Color attacker = color == Color.WHITE ? Color.BLACK : Color.WHITE;
        return isSquareAttacked(board, king.getRow(), king.getCol(), attacker);
    }

    public boolean isCheckmate(Board board, Color color){
        return isIncheck(board, color) && getLegalMoves(board, color).isEmpty();
    }
    public boolean isStalemate(Board board, Color color){
        return !isInCHeck(board, color) && getLegalMoves(board, color).isEmpty();
    }
    //Attack detection is deliberately separate from ordinary move validation: 
    //pawn attack diagonally even when the diagonal square is empty

    public boolean isSquareAttacked(Board board, int targetRow, int targetCol, Color attacker ){
        for (int row =0; row < 8; col++){
            for(int col =0; col < 8; col++){
                Piece piece = board.getPiece(row, col);
                if(piece ==null || piece.getColor() != attacker){
                    continue;
                }
                int dr = targetRow - row;
                int dc = targetCol - col;
                int ar = Math.abs(dr);
                int ac = Math.abs(dc);
                switch (piece,getType()) {
                    case PAWN:
                        int direction = attacker == Color.   WHITE ? -1 : 1;
                        if (dr == direction && ac ==1) {
                            return true;
                        }
                        break;
                    case KNIGHT:
                        if((ar ==2 && ac == 1) || (ar == 1 && ac == 2)){
                            return true;
                        }
                        break;
                    case KING:
                        if (ar <= 1 && ac <= 1 && (ar + ac > 0)){
                            return true;
                        }
                        break;
                    case BISHOP:
                        if(ar == ac && pathCleatForAttack(board, row, col, targetRow, targetCol)){
                            return true;
                        }
                        break;
                    case ROOK:
                        if((dr ==0 || dc == 0) && pathCleatForAttack(board, row, col, targetRow, targetCol)){
                            return true;
                        }
                        break;
                    default:
                        break;
                }
            }
        }
        return false;
    }
    private boolean pathCpathCleatForAttack(Board board, int fr, int fc, int tr, int tc){
        int rowStep = Integer.compare(tr, fr);
        int colStep = Integer.compare(tc, fc);
        int row = fr + rowStep;
        int col = fc + colStep;

        while(row != tr || col != tc){
            if(board.getPiece(row, col) != null){
                return false;
            }
            row += rowStep;
            col += colStep;

        }
        return true;
    }
    private Position findKing(Board board, Color color){
        for (int row = 0; row < 8; row++){
            for(int col = 0; col < 8; col++){
                Piece piece = board.getPiece(row, col);
                if (piece != null && piece.getColor() ==color && piece.getType() == PieceType.KING){
                    return new Position(row, col);
                }
            }
        }
        rerturn null;
    }
}
