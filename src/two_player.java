
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class two_player {

    JFrame frame = new JFrame("Tic Tac Toe");

    JLabel textField = new JLabel("TIC TAC TOE");

    JPanel panel = new JPanel();

    JButton[] buttons;

    Random random = new Random();

    private String currentPlayer;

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

    public two_player() {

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

        // Randomly choose the first player
        if (random.nextBoolean()) {
            currentPlayer = "X";
        } else {
            currentPlayer = "O";
        }

        textField.setText("Turn for player " + currentPlayer);

        for (int i = 0; i < 9; i++) {

            JButton button = new JButton();

            buttons[i] = button;

            button.setFocusable(false);
            button.setFont(new Font("Comic Sans", Font.PLAIN, 50));

            button.addActionListener(e -> {

                if (!button.getText().isEmpty() || isGameOver) {
                    return;
                }

                button.setText(currentPlayer);

                button.setForeground(new Color(0x00FF00));
                button.setBackground(Color.BLACK);

                if (check()) {
                    return;
                }

                currentPlayer = currentPlayer.equals("X") ? "O" : "X";

                textField.setText("Turn for player " + currentPlayer);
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

        finishGame("!!! X WINS !!!!");
    }

    void oWins(int a, int b, int c) {

        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        finishGame("!!! O WINS !!!!");
    }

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

    private boolean isMovesLeft() {

        for (int i = 0; i < 9; i++) {

            if (buttons[i].getText().isEmpty()) {
                return true;
            }
        }

        return false;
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

            SwingUtilities.invokeLater(two_player::new);

        } else {

            SwingUtilities.invokeLater(Main::new);
        }
    }
    public static void main(String[] args) {

        SwingUtilities.invokeLater(two_player::new);
    }
}
