package com.example.gameoflife;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeTest {

    @Test
    public void testToJsonContainsFields() {
        GameOfLife g = new GameOfLife(5,5);
        String s = g.toJson();
        assertTrue(s.contains("\"rows\":"));
        assertTrue(s.contains("\"cols\":"));
        assertTrue(s.contains("\"grid\":"));
    }

    @Test
    public void testRandomizeProbabilityBounds() {
        GameOfLife g = new GameOfLife(4,4);
        // probability 0 -> no live cells
        g.randomize(0.0);
        String s0 = g.toJson();
        assertEquals(0, countOnesInGrid(s0));

        // probability 1 -> all live cells
        g.randomize(1.0);
        String s1 = g.toJson();
        int total = 4*4;
        assertEquals(total, countOnesInGrid(s1));
    }

    @Test
    public void testToggleOutOfBoundsIgnored() {
        GameOfLife g = new GameOfLife(3,3);
        g.clear();
        String before = g.toJson();
        g.toggle(-1, 0);
        g.toggle(3, 3);
        String after = g.toJson();
        assertEquals(before, after);
    }

    @Test
    public void testBlockStillLife() {
        GameOfLife g = new GameOfLife(5,5);
        g.clear();
        // create 2x2 block at (1,1),(1,2),(2,1),(2,2)
        g.toggle(1,1); g.toggle(1,2); g.toggle(2,1); g.toggle(2,2);
        String before = g.toJson();
        g.step();
        String after = g.toJson();
        assertEquals(before, after, "2x2 block should be stable across a step");
    }

    @Test
    public void testBlinkerOscillator() {
        GameOfLife g = new GameOfLife(5,5);
        g.clear();
        // vertical blinker centered at row 2, col 2
        g.toggle(1,2); g.toggle(2,2); g.toggle(3,2);
        g.step();
        // after one step, there should still be three live cells
        assertEquals(3, countOnesInGrid(g.toJson()));
    }

    private int countOnesInGrid(String json) {
        int start = json.indexOf("\"grid\":");
        if (start < 0) return 0;
        int idx = json.indexOf('[', start);
        if (idx < 0) return 0;
        int depth = 0;
        int end = idx;
        for (int i = idx; i < json.length(); i++) {
            char ch = json.charAt(i);
            if (ch == '[') depth++;
            else if (ch == ']') {
                depth--;
                if (depth == 0) { end = i; break; }
            }
        }
        String gridJson = json.substring(idx, end+1);
        int ones = 0;
        for (int i = 0; i < gridJson.length(); i++) if (gridJson.charAt(i) == '1') ones++;
        return ones;
    }
}
