/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week13;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class MoveBallPanel extends JPanel {
    private static final int BALL_RADIUS = 16;
    private static final int TARGET_RADIUS = 6;
    private static final double STEP_SIZE = 4.0;
    private static final int TIMER_DELAY_MS = 16;

    private double ballX;
    private double ballY;
    private Double targetX = null;
    private Double targetY = null;
    private boolean initialized = false;

    private final List<Point2D.Double> trail = new ArrayList<>();
    private final Timer timer;

    public MoveBallPanel() {
        setPreferredSize(new Dimension(700, 500));
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ensureInitialized();
                targetX = (double) e.getX();
                targetY = (double) e.getY();

                trail.clear();
                trail.add(new Point2D.Double(ballX, ballY));

                if (!timer.isRunning()) {
                    timer.start();
                }
                repaint();
            }
        });

        timer = new Timer(TIMER_DELAY_MS, e -> stepTowardsTarget());
    }

    private void ensureInitialized() {
        if (!initialized && getWidth() > 0 && getHeight() > 0) {
            ballX = getWidth() / 2.0;
            ballY = getHeight() / 2.0;
            initialized = true;
        }
    }

    private void stepTowardsTarget() {
        if (targetX == null || targetY == null) {
            timer.stop();
            return;
        }

        double dx = targetX - ballX;
        double dy = targetY - ballY;
        double distance = Math.hypot(dx, dy);

        if (distance <= STEP_SIZE) {
            ballX = targetX;
            ballY = targetY;
            targetX = null;
            targetY = null;
            trail.clear();
            timer.stop();
            repaint();
            return;
        }

        ballX += (dx / distance) * STEP_SIZE;
        ballY += (dy / distance) * STEP_SIZE;
        trail.add(new Point2D.Double(ballX, ballY));

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ensureInitialized();

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (targetX != null && targetY != null && trail.size() > 1) {
            Path2D path = new Path2D.Double();
            Point2D.Double first = trail.get(0);
            path.moveTo(first.x, first.y);
            for (int i = 1; i < trail.size(); i++) {
                Point2D.Double p = trail.get(i);
                path.lineTo(p.x, p.y);
            }

            float[] dashPattern = {12f, 10f};
            g2.setColor(new Color(220, 53, 69, 190));
            g2.setStroke(new BasicStroke(
                2.5f,
                BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_ROUND,
                1.0f,
                dashPattern,
                0f
            ));
            g2.draw(path);
        }

        if (targetX != null && targetY != null) {
            g2.setColor(new Color(220, 53, 69));
            g2.fillOval(
                (int) Math.round(targetX - TARGET_RADIUS),
                (int) Math.round(targetY - TARGET_RADIUS),
                TARGET_RADIUS * 2,
                TARGET_RADIUS * 2
            );
        }

        g2.setColor(new Color(33, 37, 41));
        int topLeftX = (int) Math.round(ballX - BALL_RADIUS);
        int topLeftY = (int) Math.round(ballY - BALL_RADIUS);
        g2.fillOval(topLeftX, topLeftY, BALL_RADIUS * 2, BALL_RADIUS * 2);

        g2.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Move a Ball to the Clicked Point");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new MoveBallPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}