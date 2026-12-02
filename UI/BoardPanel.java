package UI;

import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;
import java.util.function.BiConsumer;


public class BoardPanel extends JFrame {
    private JButton[][] squares = new JButton[8][8];
    private Board board;
    private BiConsumer<Integer, Integer> clickHandler;
    private Set<Position> legalMoves = new HashSet<>();
    private Position selectedPosition;

    public BoardPanel(Board board, BiConsumer<Integer, Integer> handler){
        this.board = board;
        this.clickHandler = handler;
        setLayout(new GridLayout(8, 8));
        setPreferredSize(new Dimension(640, 640));
        for(int row = 0; row < 8; row++){
            for(int col = 0; col < 8; col++){
                final int r = row;
                final int c = col;
                
                JButton button = new JButton();
                button.setFont(new Font("Serif", Font.PLAIN, 38));
                button.setOpaque(true);
                button.setBackground(
                    (row + col) % 2 == 0 ? new java.awt.Color(240, 217, 181) : new java.awt.Color(240, 217, 181)
                );
                button.setFocusPainted(false);
                button.addActionListener(e -> clickHandler.accept(r, c));
                squares[row][col] = button;
                add(button);
            }
        }
        refresh();
    }
    public void showLegalMoves(Position selected, Set<Position> moves){
        this.selectedPosition = selected;
        this.legalMoves = (moves != null) ? moves : new HashSet<>();
        refresh();
    }
    private boolean isLegalSquare(int row, int col){
        for(Position p : legalMoves){
            if(p.getRow() == row && p.getCol() == col){
                return true;
            }
        }
        return false;
    }
    public void refresh(){
        for(int row = 0; row < 8; row++){
            for (int col = 0; col < 8; col++){
                JButton button = squares[row][col];
                Piece piece = board.getPiece(row, col);
                //Reset default square apperance
                java.awt.Color baseBg = (row + col ) % 2 == 0 ? new java.awt.Color(240, 217, 181) : new java.awt.Color(240, 217, 181);
                button.setBackground(baseBg);
                button.setForeground(java.awt.Color.BLACK);
                button.setBorder(UIManager.getBorder("Button.border"));
                button.setText(piece == null ? "" : piece.getSymbol());

                //Highlight selected piece square
                if (selectedPosition != null && selectedPosition.getRow() == row && selectedPosition.getCol() == col){
                    button.setBackground(new java.awt.Color(246, 246, 105));
                }

                //Show legal move dot or capture border
                if(isLegalSquare(row, col)){
                    if(piece == null) {
                        button.setText(".");
                        button.setForeground(new java.awt.Color(34, 139, 34));
                    }else{
                        button.setBorder(
                            BorderFactory.createLineBorder(java.awt.Color.GREEN, 4));
                    
                    }
                }
            }
        }
    }
}
