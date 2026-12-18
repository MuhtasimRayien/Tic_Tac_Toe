
import javax.swing.*;
import java.awt.*;

public class Main {

    private final JFrame frame = new JFrame("Tic Tac Toe");

    private final JButton singlePlayer =
            new JButton("SINGLE PLAYER");

    private final JButton twoPlayer =
            new JButton("TWO PLAYER");

    public Main() {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 650);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        ImageIcon icon = new ImageIcon("src/TicTacToe.PNG");
        Image background = icon.getImage();

        JPanel mainPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (background != null && background.getWidth(this) > 0) {
                    g.drawImage(
                            background,
                            0, 0,
                            getWidth(),
                            getHeight(),
                            this
                    );
                } else {
                    g.setColor(new Color(10, 0, 35));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }

                g.setColor(new Color(0, 0, 30, 100));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        mainPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.insets = new Insets(15, 30, 15, 30);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel(
                "TIC TAC TOE",
                JLabel.CENTER
        );

        title.setFont(new Font("Comic Sans", Font.BOLD, 40));
        title.setForeground(Color.WHITE);

        gbc.gridy = 0;
        mainPanel.add(title, gbc);

        JLabel subtitle = new JLabel(
                "CHOOSE YOUR GAME MODE",
                JLabel.CENTER
        );

        subtitle.setFont(new Font("Arial", Font.BOLD, 16));
        subtitle.setForeground(Color.CYAN);

        gbc.gridy = 1;
        mainPanel.add(subtitle, gbc);

        styleButton(
                singlePlayer,
                new Color(0x153B99)
        );

        gbc.gridy = 2;
        mainPanel.add(singlePlayer, gbc);

        styleButton(
                twoPlayer,
                new Color(0x8B174F)
        );

        gbc.gridy = 3;
        mainPanel.add(twoPlayer, gbc);

        singlePlayer.addActionListener(e -> {

            frame.dispose();

            SwingUtilities.invokeLater(single_player::new);
        });

        twoPlayer.addActionListener(e -> {

            frame.dispose();

            SwingUtilities.invokeLater(two_player::new);
        });

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 22));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setBorder(
                BorderFactory.createLineBorder(Color.CYAN, 2)
        );
        button.setPreferredSize(new Dimension(300, 65));
        button.setOpaque(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(Main::new);
    }
}
