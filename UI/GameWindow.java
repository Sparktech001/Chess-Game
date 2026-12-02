package UI;

import ai.ComputerPlayer;
import model.*;
import rules.*;

import java.util.ArrayList;
import javax.swing.*;
import model.Color;

import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class GameWindow extends  JFrame{
    private final GameState game;
    private final MoveValidator validator;
    private final GameStatus status;
    private final ComputerPlayer computer;

    private final BoardPanel boardPanel;
    private final MoveListPanel moveList;
    private final JLabel statusLabel;
    private Position selected;

    private boolean computerMode = false;
    private Color humanColor = Color.WHITE;
    private boolean computerThinking = false;

    public GameWindow(){
        game = new GameState();
        validator = new MoveValidator();
        status = new GameStatus();
        computer = new ComputerPlayer(validator);

        setTitle("SparkTech Chess Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        statusLabel = new JLabel();
        statusLabel.setFont(new Font("Sanserif", Font.BOLD, 18));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        boardPanel = new BoardPanel(game.getBoard(), this::handleClick);
        moveList = new MoveListPanel();

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, boardPanel, moveList);
        splitPane.setContinuousLayout(true);
        splitPane.setOneTouchExpandable(true);
        splitPane.setDividerSize(7);
        splitPane.setResizeWeight(0.75);
        boardPanel.setMinimumSize(new Dimension(500, 500));
        moveList.setMinimumSize(new Dimension(200, 400));

        add(buildToolbar(), BorderLayout.NORTH);
        add(statusLabel, BorderLayout.SOUTH);
        add(splitPane, BorderLayout.CENTER);

        setSize(1000, 720);
        setMinimumSize(new Dimension(850, 650));
        setLocationRelativeTo(null);
        updateStatus();
        setVisible(true);
        SwingUtilities.invokeLater(() -> splitPane.setDividerLocation(0.75));
    }
    private JPanel buildToolbar(){
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));

        JButton twoPlayersButton = new JButton("Two Players");
        twoPlayersButton.addActionListener(e -> startNewGame(false, Color.WHITE));
        toolbar.add(twoPlayersButton);

        JButton playComputerButton = new JButton("Play vs Computer");
        playComputerButton.addActionListener(e -> chooseComputerSide());
        toolbar.add(playComputerButton);

        JButton restartButton = new JButton("Restart Game");
        restartButton.addActionListener(e -> startNewGame(computerMode , humanColor));
        toolbar.add(restartButton);

        return toolbar;
    }
    private void chooseComputerSide(){
        String[] choices = {"Play as White", "Play as Black"};
        int choice = JOptionPane.showOptionDialog(this,
                "Choose your side:",
                "Play vs Computer",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                choices,
                choices[0]);
        if (choice == 0) {
            startNewGame(true, Color.WHITE);
        } else if (choice == 1) {
            startNewGame(true, Color.BLACK);
        }
    }
    private void startNewGame(boolean vsComputer, Color playerColor){
        this.computerMode = vsComputer;
        this.humanColor = playerColor;
        game.reset();
        moveList.clearMoves();
        clearSelection();
        updateStatus();
        boardPanel.refresh();
        if (computerMode && game.getCurrentTurn() != humanColor){
            scheduleComputerMove();
        }
    }
    private boolean isHumanTurn(){
        return !computerMode || game.getCurrentTurn() == humanColor;
    }
    private void handleClick(int row, int col){
        if(status.isGameOver(game)){
            showLargeDialog(status.getStatus(game));
            return;
        }
        if(computerThinking || !isHumanTurn()){
            return;
        }
        Board board = game.getBoard();
        Piece clickedPiece = board.getPiece(row, col);
        if (selected == null){
            selectFriendlyPiece(clickedPiece, row, col);
            return;
        }
        if(selected.getRow() == row && selected.getCol() == col){
            clearSelection();
            return;
        }
        Move move = new Move(selected, new Position(row, col));
        if(validator.isValidMove(board, move, game.getCurrentTurn())){
            makeMove(move, false);
        }else if (clickedPiece != null && clickedPiece.getColor() == game.getCurrentTurn()){
            selectFriendlyPiece(clickedPiece, row, col);
        }else{
            showLargeDialog("Illegal Move. Your king must remain safe.");
            clearSelection();
        }
    }
    private void selectFriendlyPiece(Piece piece, int row, int col){
        if(piece == null || piece.getColor() != game.getCurrentTurn()){
            return;
        }
        selected = new Position(row, col);
        boardPanel.showLegalMoves(selected, findLegalPositions(game.getBoard(), selected));
    }
    private Set<Position> findLegalPositions(Board board, Position from){
        Set<Position> legal = new HashSet<>();
        for(Move move : validator.getLegalMoves(game.getBoard(), game.getCurrentTurn())){
            if(move.getFrom().getRow() == from.getRow() && move.getFrom().getCol() == from.getCol()){
                legal.add(move.getTo());
            }
        }
        return legal;
    }
    private void makeMove(Move move, boolean byComputer){
        Board board = game.getBoard();
        Position from = move.getFrom();
        Position to = move.getTo();
        Piece movingPiece = board.getPiece(from.getRow(), from.getCol());
        Piece capturedPiece = board.getPiece(to.getRow(), to.getCol());

        board.movePiece(move);
        //This starter engine promotes a pawn to a queen. human promotion can be slected

        if(movingPiece.getType() == PieceType.PAWN && (to.getRow() == 0 || to.getRow() == 7)){
            PieceType promoted = byComputer ? PieceType.QUEEN : PromotionDialog.choosePromotion();
            board.setPiece(to.getRow(), to.getCol(), new Piece(promoted, movingPiece.getColor()));
        }
        String notation = coordinateName(from) + (capturedPiece == null ? "-" : "x") + coordinateName(to);
        if(movingPiece.getType() == PieceType.PAWN && (to.getRow() == 0 || to.getRow() == 7)){
            notation += "=Q";
        }
        moveList.addMove((byComputer ? "Computer: " : "You: ")+ notation);
        game.switchTurn();
        clearSelection();
        updateStatus();
        boardPanel.refresh();
        if(status.isGameOver(game)){
            String finalStatus = status.getStatus(game);
            SwingUtilities.invokeLater(() -> showLargeDialog(finalStatus));
            return;
        }
        if(computerMode && game.getCurrentTurn() != humanColor) {
            scheduleComputerMove();
        }
        
    }
    private String coordinateName(Position p){
        return "" + (char)('a' + p.getCol()) + (8 - p.getRow());
    }
    private void scheduleComputerMove(){
        if(!computerMode || status.isGameOver(game)){
            return;
        }
        computerThinking = true;
        statusLabel.setText("Computer is thinking... ");
        Timer timer = new Timer(450, e ->{
            ((Timer) e.getSource()).stop();
            if (!computerMode || game.getCurrentTurn() == humanColor || status.isGameOver(game)){
                computerThinking = false;
                updateStatus();
                return;
            }
            Move chosen = computer.chooseMove(game.getBoard(), game.getCurrentTurn());
            computerThinking = false;
            if(chosen == null){
                updateStatus();
                return;
            }
            makeMove(chosen, true);
        });
        timer.setRepeats(false);
        timer.start();

    }
    private void clearSelection(){
        selected = null;
        boardPanel.showLegalMoves(null, new HashSet<>());
    }
    private void updateStatus(){
        String mode = computerMode ? "  |  vs Computer" : "  |   Two Players";
        statusLabel.setText(status.getStatus(game) + mode);

    }
    private void showLargeDialog(String message){
        JOptionPane pane = new JOptionPane(message, JOptionPane.INFORMATION_MESSAGE);
        JDialog dialog = pane.createDialog(this, "Chess Game");
        dialog.setSize(450, 220);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}
