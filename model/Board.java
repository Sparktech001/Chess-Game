package model;

public class Board {
    //Matrix containing the square of the board
    private final Piece[][] board = new Piece[8][8];
    //constructor of the board
    public Board() {
        initializeBoard();
    }

    public Board(Board other){
        for (int row=0; row < 8; row++ ){
            for(int col =0; col < 8; col++){
                board[row][col] = other.board[row][col];
            }
        }
    }
    public Piece getPiece(int row, int col){
        return isInside(row, col) ? board[row][col] : null;
    }
    public Piece setPiece(int row, int col, Piece piece){
        if (!isInside(row, col)) throw new IndexOutOfBoundsException("Square Outside Board");
        board[row][col] = piece;
    }
    public void movePiece(Move move){
        Position from = move.getFrom();
        Position to = move.getTo();
        Piece piece = getPiece(from.getRow(), from.getCol());
        setPiece(to.getRow(), to.getCol(), piece);
        setPiece(from.getRow(), from.getCol(), null);
    }
    public Board copy(){
        return new Board(this);
    }
    public void reset(){
        for(int row=0; row <8; row++){
            for(int col =0; col<8; col++){
                board [row][col] = null;
            }
        }
        initializeBoard();
    }
    public static boolean isInside(int row, int col){
        return row >= 0 && row< 8 && col >= 0 && col < 8;
    }

    private void initializeBoard(){
        PieceType[] backRow = {
            PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP, PieceType.QUEEN,
            PieceType.KING, PieceType.BISHOP, PieceType.KNIGHT, PieceType.ROOK
        };
        for (int col = 0; col < 8; col++){
            setPiece(0, col, new Piece(backRow[col], Color.BLACK));
            setPiece(1, col, new Piece(PieceType.PAWN, Color.BLACK));
            setPiece(6, col, new Piece(PieceType.PAWN, Color.WHITE));
            setPiece(7, col, new Piece(backRow[col], Color.WHITE));
        }
    }
}
