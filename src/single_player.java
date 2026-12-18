
import javax.swing.*;
import java.awt.*;

public class single_player {

    final boolean[] isPlayer1 = {false};

    JFrame frame = new JFrame("Tic Tac Toe");

    JLabel textField = new JLabel("TIC TAC TOE");

    JPanel panel = new JPanel();

    JButton[] buttons;

    private boolean isGameOver = false;

    private final int[][] winningLines = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8},
            {0, 3, 6},
            {1, 4, 7},
            {2, 5, 8},
            {0, 4, 8},
            {2, 4, 6}
    };

    public single_player() {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 650);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        textField.setBackground(Color.BLACK);
        textField.setPreferredSize(new Dimension(300, 75));
        textField.setForeground(new Color(0xAAFF12));
        textField.setHorizontalAlignment(JLabel.CENTER);
        textField.setFont(new Font("Comic Sans", Font.BOLD, 30));
        textField.setOpaque(true);

        panel.setPreferredSize(new Dimension(450, 450));
        panel.setLayout(new GridLayout(3, 3));

        buttons = new JButton[9];

        for (int i = 0; i < 9; i++) {

            JButton button = new JButton();

            buttons[i] = button;

            button.setFocusable(false);
            button.setFont(new Font("Comic Sans", Font.PLAIN, 50));

            button.addActionListener(e -> {

                if (!button.getText().isEmpty()
                        || isGameOver
                        || isPlayer1[0]) {
                    return;
                }

                // Player X move
                button.setText("X");
                button.setForeground(new Color(0x00FF00));
                button.setBackground(Color.BLACK);

                textField.setText("Turn for player O");

                if (check()) {
                    return;
                }

                // AI turn
                isPlayer1[0] = true;

                textField.setText("AI is thinking");

                Timer timer = new Timer(300, event -> {

                    int bestMove = findBestMove();

                    if (bestMove != -1 && !isGameOver) {

                        buttons[bestMove].setText("O");
                        buttons[bestMove].setForeground(
                                new Color(0x00FF00)
                        );
                        buttons[bestMove].setBackground(Color.BLACK);

                        if (!check()) {
                            textField.setText("Turn for player X");
                        }
                    }

                    isPlayer1[0] = false;
                });

                timer.setRepeats(false);
                timer.start();

            });

            panel.add(button);
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.add(textField, BorderLayout.NORTH);

        frame.setVisible(true);
    }

    boolean check() {

        for (int[] line : winningLines) {

            int a = line[0];
            int b = line[1];
            int c = line[2];

            String mark = buttons[a].getText();

            if (!mark.isEmpty()
                    && mark.equals(buttons[b].getText())
                    && mark.equals(buttons[c].getText())) {

                if (mark.equals("X")) {
                    xWins(a, b, c);
                } else {
                    oWins(a, b, c);
                }

                return true;
            }
        }

        if (!isMovesLeft()) {

            finishGame("!! DRAW !!");

            return true;
        }

        return false;
    }

    void xWins(int a, int b, int c) {

        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        finishGame("!!! YOU WIN !!!!");
    }

    void oWins(int a, int b, int c) {

        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        finishGame("!!! YOU LOSE !!!!");
    }

    // End game
    private void finishGame(String message) {

        if (isGameOver) {
            return;
        }

        isGameOver = true;

        textField.setText(message);

        for (int i = 0; i < 9; i++) {
            buttons[i].setEnabled(false);
        }

        Timer timer = new Timer(400, e -> reset());
        timer.setRepeats(false);
        timer.start();
    }

    void reset() {

        int option = JOptionPane.showConfirmDialog(
                frame,
                "Do you want to play again?",
                "Reset",
                JOptionPane.YES_NO_OPTION
        );

        frame.dispose();

        if (option == JOptionPane.YES_OPTION) {

            SwingUtilities.invokeLater(single_player::new);

        } else {

            SwingUtilities.invokeLater(Main::new);
        }
    }
    private boolean isMovesLeft() {

        for (int i = 0; i < 9; i++) {

            if (buttons[i].getText().isEmpty()) {
                return true;
            }
        }

        return false;
    }

    private int evaluateBoard() {

        if (checkWinCondition("O")) {
            return 10;
        }

        if (checkWinCondition("X")) {
            return -10;
        }

        return 0;
    }

    private boolean checkWinCondition(String mark) {

        for (int[] line : winningLines) {

            if (buttons[line[0]].getText().equals(mark)
                    && buttons[line[1]].getText().equals(mark)
                    && buttons[line[2]].getText().equals(mark)) {

                return true;
            }
        }

        return false;
    }

    private int minimax(int depth, boolean isMax) {

        int score = evaluateBoard();

        if (score == 10) {
            return score - depth;
        }

        if (score == -10) {
            return score + depth;
        }

        if (!isMovesLeft()) {
            return 0;
        }

        if (isMax) {

            int best = Integer.MIN_VALUE;

            for (int i = 0; i < 9; i++) {

                if (buttons[i].getText().isEmpty()) {

                    buttons[i].setText("O");

                    best = Math.max(
                            best,
                            minimax(depth + 1, false)
                    );

                    buttons[i].setText("");
                }
            }

            return best;
        }

        else {

            int best = Integer.MAX_VALUE;

            for (int i = 0; i < 9; i++) {

                if (buttons[i].getText().isEmpty()) {

                    buttons[i].setText("X");

                    best = Math.min(
                            best,
                            minimax(depth + 1, true)
                    );

                    buttons[i].setText("");
                }
            }

            return best;
        }
    }

    private int findBestMove() {

        int bestVal = Integer.MIN_VALUE;

        int bestMove = -1;

        for (int i = 0; i < 9; i++) {

            if (buttons[i].getText().isEmpty()) {

                buttons[i].setText("O");

                int moveVal = minimax(0, false);

                buttons[i].setText("");

                if (moveVal > bestVal) {

                    bestVal = moveVal;
                    bestMove = i;
                }
            }
        }

        return bestMove;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(single_player::new);
    }
}
