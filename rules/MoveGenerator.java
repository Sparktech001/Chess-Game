package rules;

import model.*;

public class MoveGenerator {
    public boolean isValidPattern(Piece piece, Position from, Position to, Board board){
        int rowDiff = to.getRow() - from.getRow();
        int colDiff = to.getCol() - from.getCol();

        int r = Math.abs(rowDiff);
        int c = Math.abs(colDiff);

        switch (piece.getType()){
            case PAWN:
                int direction = piece.getColor() == Color.WHITE ? -1 : 1;
                int startRow = piece.getColor() == Color.WHITE ? 6 : 1;
                
                if (colDiff == 0 && rowDiff == direction && board.getPiece(to.getRow(), to.getCol()) == null){
                    return  true;
                }
                if (colDiff == 0 && rowDiff == 2 * direction && from.getRow() == startRow && board.getPiece(from.getRow() + direction, from.getCol()) ==null){
                    return true;
                }
                if (c ==1 && rowDiff == direction && board.getPiece(to.getRow(), to.getCol()) != null){
                    return true;
                }
                return false;
            case ROOK:
                return rowDiff == 0 || colDiff == 0;
            case BISHOP:
                return r == c;
            case QUEEN: 
                return rowDiff == 0 || colDiff == 0 || r == c;
            case KNIGHT:
                return(r == 2 && c == 1 ) || (r ==1 && c ==2);
            case KING:
                return r <= 1 && c<= 1 && (r + c > 0);
        }
        return false;
    }
    public boolean isPathClear(Position from, Position to, Board board){
        int rowStep = Integer.compare(to.getRow(), from.getRow());
        int colStep = Integer.compare(to.getCol(), from.getCol());

        int row = from.getRow() + rowStep;
        int col = from.getCol() + colStep;

        while(row != to.getRow() || col != to.getCol()){
            if(board.getPiece(row, col) != null){
                return false;
            }

            row += rowStep;
            col += colStep;
        }
        return true;
    }
}
