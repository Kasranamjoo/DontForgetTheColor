package DontForgetColor;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Farbe nicht vergessen");
        frame.setSize(450, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 5, 10, 10));
        JButton[] buttons = new JButton[25];
        ArrayList<Integer> farbigeButtons = new ArrayList<>();

        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new JButton();
            buttons[i].setBackground(Color.LIGHT_GRAY);
            buttons[i].setOpaque(true);
            buttons[i].setBorderPainted(false);
            panel.add(buttons[i]);
        }

        JButton startButton = new JButton("Start");
        startButton.setPreferredSize(new Dimension(100, 40));

        frame.add(panel, BorderLayout.CENTER);
        frame.add(startButton, BorderLayout.SOUTH);
        frame.setVisible(true);

        startButton.addActionListener(e -> {
            startButton.setEnabled(false);
            for (JButton button : buttons) {
                button.setBackground(Color.LIGHT_GRAY);
                button.setEnabled(true);  // Buttons aktivieren
            }

            Random rand = new Random();
            int anzahl = rand.nextInt(4) + 5;
            farbigeButtons.clear();

            ArrayList<Integer> indices = new ArrayList<>();
            for (int i = 0; i < buttons.length; i++) {
                indices.add(i);
            }
            Collections.shuffle(indices);
            for (int i = 0; i < anzahl; i++) {
                buttons[indices.get(i)].setBackground(Color.RED);
                farbigeButtons.add(indices.get(i));
            }

            Timer timer = new Timer(5000, e1 -> {
                for (JButton button : buttons) {
                    button.setBackground(Color.LIGHT_GRAY);
                    button.setEnabled(true);
                }
            });
            timer.setRepeats(false);
            timer.start();
        });

        for (JButton button : buttons) {
            button.addActionListener(e -> {
                if (farbigeButtons.contains(getButtonIndex(buttons, button))) {
                    button.setBackground(Color.GREEN);

                    if (farbigeButtons.stream().allMatch(index -> buttons[index].getBackground() == Color.GREEN)) {
                        JOptionPane.showMessageDialog(frame, "Gewonnen! Du hast alle richtigen Buttons geklickt.");
                        System.exit(0);  // Spiel beenden
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Game Over! Falscher Klick.");
                    System.exit(0);  // Spiel beenden
                }
            });
        }
    }

    private static int getButtonIndex(JButton[] buttonArray, JButton button) {
        for (int i = 0; i < buttonArray.length; i++) {
            if (buttonArray[i] == button) {
                return i;
            }
        }
        return -1;
    }
}
