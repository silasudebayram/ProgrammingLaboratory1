/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labweek11;

import javax.swing.*;
import java.awt.*;

public class TrafficLightController extends JFrame {

    static class SignalPanel extends JPanel {
        private int phase = 0;
        private int seconds = 0;
        private final int[] durations = {10, 3, 7};
        private final Color[] bright = {Color.RED, Color.YELLOW, Color.GREEN};
        private final Color[] dim = {new Color(90, 20, 20), new Color(90, 90, 20), new Color(20, 90, 20)};
        private final String[] names = {"Red", "Yellow", "Green"};
        private final Timer timer;

        SignalPanel() {
            setPreferredSize(new Dimension(200, 400));
            setBackground(Color.WHITE);
            timer = new Timer(1000, e -> tick());
            timer.start();
        }

        private void tick() {
            seconds++;
            if (seconds >= durations[phase]) {
                phase = (phase + 1) % 3;
                seconds = 0;
            }
            repaint();
        }

        void restart() {
            phase = 0;
            seconds = 0;
            timer.restart();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int housingW = 100;
            int housingH = 300;
            int x = (w - housingW) / 2;
            int y = (h - housingH) / 2;

            g2.setColor(Color.DARK_GRAY);
            g2.fillRoundRect(x, y, housingW, housingH, 30, 30);

            int d = 70;
            int gap = (housingH - 3 * d) / 4;
            int cx = x + (housingW - d) / 2;

            for (int i = 0; i < 3; i++) {
                int cy = y + gap + i * (d + gap);
                g2.setColor(i == phase ? bright[i] : dim[i]);
                g2.fillOval(cx, cy, d, d);
            }

            String text = names[phase] + " - " + (durations[phase] - seconds) + " s";
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, (w - fm.stringWidth(text)) / 2, y + housingH + 30);
        }
    }

    public TrafficLightController() {
        super("Traffic Light Controller");
        SignalPanel panel = new SignalPanel();
        JButton restart = new JButton("Restart");
        restart.addActionListener(e -> panel.restart());

        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(restart, BorderLayout.SOUTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TrafficLightController::new);
    }
}
