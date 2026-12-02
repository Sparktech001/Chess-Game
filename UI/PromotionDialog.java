package UI;

import model.*;
import javax.swing.*;

public class PromotionDialog {
    public static PieceType choosePromotion(){
        String[] options = {
            "Queen", "Rook", "Bishop", "Knight"
        };
        int choice = JOptionPane.showOptionDialog(null,
             "Choose your promotion:",
             "Pawn Promotion", 
             JOptionPane.DEFAULT_OPTION,
             JOptionPane.QUESTION_MESSAGE,
              null,
               options,
                options[0]);

        switch (choice){
            case 1: return PieceType.ROOK;
            case 2: return PieceType.BISHOP;
            case 3: return PieceType.KNIGHT;
            default: return PieceType.QUEEN;
        }
    }
}
