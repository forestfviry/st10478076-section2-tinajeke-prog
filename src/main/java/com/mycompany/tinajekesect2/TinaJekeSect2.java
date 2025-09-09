/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tinajekesect2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;
/**
 *
 * @author RC_Student_lab
 */
// base class for timer sessions
class TimerBase {
    protected int durationSeconds;
    protected boolean isCompleted;

    public TimerBase(int durationSeconds) {
        this.durationSeconds = durationSeconds;
        this.isCompleted = false;
    }

    public void markComplete() {
        isCompleted = true;
    }

    public boolean isDone() {
        return isCompleted;
    }

    public int getDuration() {
        return durationSeconds;
    }
}

    // subclass that extends the base timer and contains the main method
    public class TinaJekeSect2 extends TimerBase {

    public TinaJekeSect2(int durationSeconds) {
        super(durationSeconds); // calls the superclass constructor
    }

    // static variables used across the app
    private static int secondsPassed = 0;
    private static Timer timer;
    private static boolean passcodeAccepted = false;
    private static boolean timerCompleted = false;
    private static int timerDurationSeconds = 0;

        // array to store up to 5 previous timer sessions
        static TimerBase[] sessionHistory = new TimerBase[5];
        static int sessionCount = 0;

        public static void main(String[] args) {
        // create the main window
        JFrame frame = new JFrame("countdown timer with passcode");
        frame.setSize(500, 320);
        frame.setLayout(new BorderLayout());

        // define colors
        Color babyPink = new Color(255, 182, 193);
        Color darkGray = Color.DARK_GRAY;
        Color hotPink = new Color(255, 105, 180);

        frame.getContentPane().setBackground(babyPink);

        // label to show time remaining
        JLabel timerLabel = new JLabel("time remaining: 00:00", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        timerLabel.setForeground(darkGray);
        timerLabel.setOpaque(true);
        timerLabel.setBackground(babyPink);
        frame.add(timerLabel, BorderLayout.NORTH);

        // progress bar to show timer progress
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setForeground(hotPink);
        frame.add(progressBar, BorderLayout.CENTER);

        // input panel for user controls
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBackground(babyPink);

        JTextField minutesField = new JTextField();
        JPasswordField passcodeField = new JPasswordField();
        JCheckBox darkModeToggle = new JCheckBox("dark mode");
        JButton submitButton = new JButton("submit passcode");

        inputPanel.add(new JLabel("set timer (minutes):"));
        inputPanel.add(minutesField);
        inputPanel.add(new JLabel("enter passcode:"));
        inputPanel.add(passcodeField);
        inputPanel.add(darkModeToggle);
        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel(""));
        inputPanel.add(submitButton);

        frame.add(inputPanel, BorderLayout.SOUTH);

        // prevent closing the window while timer is running
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (timer != null) {
                    timer.cancel(); // stop timer
                }
                secondsPassed = 0;
                timerCompleted = false;
                JOptionPane.showMessageDialog(frame, "timer has been reset due to close attempt.");
            }
        });

        // toggle dark mode
        darkModeToggle.addActionListener(e -> {
            boolean darkMode = darkModeToggle.isSelected();
            Color bg = darkMode ? darkGray : babyPink;
            Color fg = darkMode ? Color.WHITE : darkGray;

            frame.getContentPane().setBackground(bg);
            inputPanel.setBackground(bg);
            timerLabel.setBackground(bg);
            timerLabel.setForeground(fg);
            darkModeToggle.setBackground(bg);
            progressBar.setForeground(darkMode ? Color.CYAN : hotPink);
        });

        // handle passcode and start/reset timer
        submitButton.addActionListener(e -> {
            String enteredCode = new String(passcodeField.getPassword());
            String minutesText = minutesField.getText();

            if (!enteredCode.equals("1234")) {
                JOptionPane.showMessageDialog(frame, "incorrect passcode.");
                passcodeField.setText("");
                return;
            }

            // validate input using while loop
            int minutes = 0;
            while (true) {
                try {
                    minutes = Integer.parseInt(minutesText);
                    if (minutes <= 0) throw new NumberFormatException();
                    break;
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "please enter a valid number of minutes.");
                    return;
                }
            }

            // store session in array using for loop
            if (sessionCount < sessionHistory.length) {
                sessionHistory[sessionCount] = new TinaJekeSect2(minutes * 60);
                sessionCount++;
            } else {
                JOptionPane.showMessageDialog(frame, "session history full. oldest session will be overwritten.");
                for (int i = 1; i < sessionHistory.length; i++) {
                    sessionHistory[i - 1] = sessionHistory[i];
                }
                sessionHistory[sessionHistory.length - 1] = new TinaJekeSect2(minutes * 60);
            }

            if (!passcodeAccepted) {
                timerDurationSeconds = minutes * 60;
                passcodeAccepted = true;
                JOptionPane.showMessageDialog(frame, "timer started for " + minutesText + " minute(s). you may now close the window after it finishes.");
            } else {
                JOptionPane.showMessageDialog(frame, "passcode accepted again. timer reset.");
            }

            if (timer != null) timer.cancel(); // stop old timer
            secondsPassed = 0;
            timerCompleted = false;

            timer = new Timer();
            TimerTask task = createCountdownTask(timerLabel, progressBar);
            timer.scheduleAtFixedRate(task, 0, 1000); // update every second

            passcodeField.setText(""); // clear passcode
        });

        frame.setVisible(true); // show window
    }

    // method to create the countdown task
    private static TimerTask createCountdownTask(JLabel label, JProgressBar bar) {
        return new TimerTask() {
            @Override
            public void run() {
                secondsPassed++;
                int remaining = timerDurationSeconds - secondsPassed;

                int minutes = remaining / 60;
                int seconds = remaining % 60;
                String timeFormatted = String.format("%02d:%02d", Math.max(minutes, 0), Math.max(seconds, 0));
                label.setText("time remaining: " + timeFormatted);

                int progress = (int) (((double) secondsPassed / timerDurationSeconds) * 100);
                bar.setValue(Math.min(progress, 100));

                if (secondsPassed >= timerDurationSeconds) {
                    timer.cancel();
                    timerCompleted = true;
                    Toolkit.getDefaultToolkit().beep(); // play beep
                    SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(null, "⏰ time's up! you may now close the window.")
                    );
                }
            }
        };
    }
}
