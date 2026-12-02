package UI;

import javax.swing.*;
import java.awt.*;

public class MoveListPanel extends JPanel {
    private DefaultListModel<String> model;
    private JList<String> moveList;

    public MoveListPanel(){
        setLayout(new BorderLayout(5, 5));
        setPreferredSize(new Dimension(240, 640));
        setMinimumSize(new Dimension(200, 640));

        model = new DefaultListModel<>();
        moveList = new JList<>(model);

        moveList.setFont(new Font("SansSerif", Font.PLAIN, 16));

        moveList.setFixedCellHeight(30);

        moveList.setPrototypeCellValue("12. o-o-o     12... o-o-o");
        JLabel heading = new JLabel("Move History");
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));
        heading.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        JScrollPane scrollPane = new JScrollPane(moveList);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(heading, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    public void addMove(String move){
        model.addElement(move);
         //Automatically scroll to the latest move
         int lastIndex = model.getSize() - 1;
         moveList.ensureIndexIsVisible(lastIndex);
    }
    public void clearMoves(){
        model.clear();
    }
}
