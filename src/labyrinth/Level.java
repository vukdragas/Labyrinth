/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinth;

/**
 *
 * @author wolfd
 */

import java.awt.Graphics;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Represents a single labyrinth level. A level is loaded from a plain text file in
 * which the characters 'X' or '#' represent wall tiles, '.'
 * represents empty floor, and all other characters are treated as empty floor.
 */
public class Level {
    private boolean[][] walls;
    private int rows, cols;
    private int cellSize; 

    /** 
     * Constructs an empty Level.
     */
    public Level() {
        this.cellSize = 24;
    }
    /**
     * Loads a level from a text file. Each line becomes one row of the grid.
     * Lines of differing lengths are padded with spaces. Walls are identified by
     * the characters 'X' and '#'.
     *
     * @param f the level file to load
     * @throws IOException if the file cannot be read
     */
    public void loadFromFile(File f) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
        rows = lines.size();
        cols = 0;
        for (String s : lines) cols = Math.max(cols, s.length());
        walls = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            String s = lines.get(r);
            for (int c = 0; c < cols; c++) {
                char ch = (c < s.length()) ? s.charAt(c) : ' ';
                walls[r][c] = (ch == 'X' || ch == '#'); 
            }
        }
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    /**
     * Determines whether a given grid coordinate contains a wall. Out-of-bounds
     * coordinates are treated as walls for safety, preventing movement outside
     * the level boundaries.
     *
     * @param gx the x-coordinate (column index)
     * @param gy the y-coordinate (row index)
     * @return true if the position is a wall or out-of-bounds;
     *         false otherwise
     */
    public boolean isWall(int gx, int gy) {
        if (gy < 0 || gy >= rows || gx < 0 || gx >= cols) return true;
        return walls[gy][gx];
    }
     /**
     * Draws the portion of the level visible within a given Manhattan distance
     * (the "view radius") from a central coordinate. Visible tiles are drawn in
     * light or dark grey depending on whether they are walls; out-of-view tiles
     * are filled with black to simulate darkness.
     *
     * @param g          the graphics context used for rendering
     * @param cellSize   size of each square cell in pixels
     * @param offsetX    horizontal pixel offset of the drawing area
     * @param offsetY    vertical pixel offset of the drawing area
     * @param viewX      player's current grid X position (center of visibility)
     * @param viewY      player's current grid Y position (center of visibility)
     * @param viewRadius Manhattan radius of visibility from (viewX, viewY)
     */

    public void draw(Graphics g, int cellSize, int offsetX, int offsetY, int viewX, int viewY, int viewRadius) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int man = Math.abs(c - viewX) + Math.abs(r - viewY);
                if (man <= viewRadius) {
                    int px = offsetX + c * cellSize;
                    int py = offsetY + r * cellSize;
                    if (isWall(c, r)) {
                        g.setColor(java.awt.Color.DARK_GRAY);
                        g.fillRect(px, py, cellSize, cellSize);
                    } else {
                        g.setColor(java.awt.Color.LIGHT_GRAY);
                        g.fillRect(px, py, cellSize, cellSize);
                    }
                    g.setColor(java.awt.Color.GRAY);
                    g.drawRect(px, py, cellSize, cellSize);
                } else {
                    int px = offsetX + c * cellSize;
                    int py = offsetY + r * cellSize;
                    g.setColor(java.awt.Color.BLACK);
                    g.fillRect(px, py, cellSize, cellSize);
                }
            }
        }
    }
}
