/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.tinajekesect2;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */

public class TinaJekeSect2Test {

    @Test
    public void testTimerInitialization() {
        // create a timer with 120 seconds
        TinaJekeSect2 timer = new TinaJekeSect2(120);
        assertEquals(120, timer.getDuration());
        assertFalse(timer.isDone());
    }

    @Test
    public void testMarkComplete() {
        // mark the timer as complete
        TinaJekeSect2 timer = new TinaJekeSect2(60);
        timer.markComplete();
        assertTrue(timer.isDone());
    }

    @Test
    public void testSessionHistoryStorage() {
        // simulate storing multiple sessions
        TimerBase[] history = new TimerBase[3];
        history[0] = new TinaJekeSect2(30);
        history[1] = new TinaJekeSect2(60);
        history[2] = new TinaJekeSect2(90);

        assertEquals(30, history[0].getDuration());
        assertEquals(60, history[1].getDuration());
        assertEquals(90, history[2].getDuration());
    }

    @Test
    public void testInvalidDurationHandling() {
        // test negative duration (should still store but logic may reject in main app)
        TinaJekeSect2 timer = new TinaJekeSect2(-10);
        assertEquals(-10, timer.getDuration());
        assertFalse(timer.isDone());
    }
}