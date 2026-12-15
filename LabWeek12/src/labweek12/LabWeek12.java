package LabWeek12;

import java.awt.BorderLayout;
import java.awt.Label;
import javax.swing.*;

public class LabWeek12 {

    public static int second;
    public static int minute = 0;

    public static void main(String[] args) {

        JFrame f = new JFrame("Stopwatch with Recorded Times");
        JPanel p = new JPanel();
        JLabel elapsedTime = new JLabel("Elapsed Time");
        JLabel l = new JLabel("");
        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton record = new JButton("Record");
        JButton restart = new JButton("Restart");
        JTextArea area = new JTextArea(11, 15);
        JLabel control = new JLabel("Controls");
        JLabel recorded = new JLabel("Recorded Times");

        Timer timer = new Timer(1000, e -> {
            second++;
            if (second < 10) {
                l.setText("0" + minute + ":0" + second);
            } else if (second >= 10 && second < 60) {
                l.setText("00" + ":" + second);
            } else {
                minute++;
                second = 0;
                l.setText("0" + minute + ":0" + second);
            }
        });

        timer.start();

        start.addActionListener((e) -> {
            timer.start();
        });

        stop.addActionListener((e) -> {
            timer.stop();
        });

        record.addActionListener((e) -> {
            area.append(l.getText() + "\n");
        });

        restart.addActionListener((e) -> {
            timer.restart();
            l.setText("00:00");
            area.setText("");
            second = 0;
            minute = 0;
        });

        f.add(p);
        p.add(elapsedTime);
        p.add(l);
        p.add(control);
        p.add(start);
        p.add(stop);
        p.add(restart);
        p.add(record);
        p.add(recorded);
        p.add(area);

        f.setSize(350, 420);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}