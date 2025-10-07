package calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class calculator_GUI extends JFrame {
    private JTextField display;
    private calculator_logic logic = new calculator_logic();

    public calculator_GUI() {
        setTitle("Calculator_de_buzunar");
        setSize(360, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);
        setLayout(new BorderLayout(10, 10));

        // Display
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Consolas", Font.BOLD, 32));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        // Butoane
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBackground(Color.BLACK);

        String[] buttons = {
            "7", "8", "9", "÷",
            "4", "5", "6", "×",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 26));
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(100, 0, 0)); // roșu închis

            if (text.equals("=")) btn.setBackground(new Color(255, 80, 0)); // portocaliu
            if (text.equals("C")) btn.setBackground(new Color(200, 0, 0)); // roșu aprins
            if ("÷×-+".contains(text)) btn.setBackground(new Color(150, 0, 0));

            btn.setOpaque(true);
            btn.addActionListener(e -> {
                String result = logic.process(text, display.getText());
                display.setText(result);
            });

            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(calculator_GUI::new);
    }
}
