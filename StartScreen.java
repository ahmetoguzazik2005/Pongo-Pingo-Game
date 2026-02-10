import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StartScreen extends JFrame implements ActionListener {
    ImageIcon pong;
    JButton jButton;
    JTextField jTextField;

    StartScreen() {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        pong = new ImageIcon("pong1.jpg");

        JPanel panelMain = new JPanel();
        add(panelMain);
        panelMain.setLayout(new BorderLayout(10, 10));
        panelMain.setBackground(Color.BLACK);

        // NORTH - Title
        JPanel panel1 = new JPanel();
        panel1.setBackground(Color.BLACK);
        JLabel label1 = new JLabel("Welcome to the Ping Popong (zort) Game");
        label1.setForeground(new Color(11, 184, 20));
        label1.setFont(new Font("Arial", Font.ITALIC, 40));
        panel1.add(label1);
        panelMain.add(panel1, BorderLayout.NORTH);

        // CENTER - Image
        JPanel panel2 = new JPanel();
        panel2.setBackground(Color.BLACK);
        JLabel pongLabel = new JLabel();
        pongLabel.setIcon(pong);
        panel2.add(pongLabel);
        panelMain.add(panel2, BorderLayout.CENTER);

        // SOUTH - Score input and Start button
        JPanel panel3 = new JPanel();
        panel3.setBackground(Color.BLACK);
        panel3.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JLabel label21 = new JLabel("Enter end Score: ");
        label21.setForeground(new Color(11, 184, 20));
        label21.setFont(new Font("Arial", Font.ITALIC, 30));
        panel3.add(label21);

        jTextField = new JTextField();
        jTextField.setBackground(Color.BLACK);
        jTextField.setPreferredSize(new Dimension(80, 40));
        jTextField.setFont(new Font("Consolas", Font.PLAIN, 30));
        jTextField.setForeground(new Color(11, 184, 20));
        jTextField.setCaretColor(Color.white);
        jTextField.setBorder(BorderFactory.createLineBorder(new Color(11, 184, 20), 2));
        panel3.add(jTextField);

        jButton = new JButton("Start");
        jButton.setBackground(new Color(11, 184, 20));
        jButton.setForeground(Color.BLACK);
        jButton.setFont(new Font("Consolas", Font.BOLD, 30));
        jButton.setFocusPainted(false);
        jButton.addActionListener(this);
        panel3.add(jButton);

        panelMain.add(panel3, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jButton) {
            String text = jTextField.getText();
            boolean allNumber = true;

            if (text.isEmpty()) {
                allNumber = false;
            } else {
                for (int i = 0; i < text.length(); i++) {
                    if (!Character.isDigit(text.charAt(i))) {
                        allNumber = false;
                    }
                }
            }

            if (allNumber) {
                dispose();
                new GameFrame(Integer.valueOf(text));
            }
        }
    }
}