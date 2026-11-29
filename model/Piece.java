package model;

public class Piece {
    private PieceType type;
    private Color color;

    public Piece(PieceType type, Color color){
        this.type = type;
        this.color = color;
    }
    public PieceType getType(){
        return type;
    }
    public Color getColor(){
        return color;
    }

    public String getSymbol(){
        switch (type){
            case KING: return color == Color.WHITE ? "\u2654" : "\u265A";
            case QUEEN: return color == Color.WHITE ? "\u2655" : "\u265B";
            case ROOK: return color == Color.WHITE ? "\u2655" : "\u265C";
            case BISHOP: return color == Color.WHITE ? "\u2655" : "\u265D";
            case KNIGHT: return color == Color.WHITE ? "\u2655" : "\u265E";
            case PAWN: return color == Color.WHITE ? "\u2655" : "\u265F";
            default: return "";
        }
    }
}
