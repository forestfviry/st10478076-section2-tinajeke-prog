/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.tinajekesect2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import javax.swing.*;

/**
 *
 * @author RC_Student_lab
 */
public class TimerBaseTest {
    
    

    @Test
    public void testCountdownFormatting() {
        // simulate 90 seconds remaining
        int remaining = 90;
        int minutes = remaining / 60;
        int seconds = remaining % 60;
        String timeFormatted = String.format("%02d:%02d", Math.max(minutes, 0), Math.max(seconds, 0));

        assertEquals("01:30", timeFormatted);
    }

    @Test
    public void testProgressCalculation() {
        // simulate progress at halfway point
        int totalDuration = 120;
        int secondsPassed = 60;
        int progress = (int) (((double) secondsPassed / totalDuration) * 100);

        assertEquals(50, progress);
    }

    @Test
    public void testProgressBarUpdate() {
        // create a progress bar and update its value
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(75);

        assertEquals(75, bar.getValue());
    }

    @Test
    public void testTimerCompletionFlag() {
        // simulate timer reaching end
        int totalDuration = 60;
        int secondsPassed = 60;
        boolean timerCompleted = secondsPassed >= totalDuration;

        assertTrue(timerCompleted);
    }

    @Test
    public void testLabelUpdate() {
        // create a label and update its text
        JLabel label = new JLabel();
        label.setText("time remaining: 00:45");

        assertEquals("time remaining: 00:45", label.getText());
    }

}
