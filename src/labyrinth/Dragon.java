/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinth;

/**
 *
 * @author wolfd
 */

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents an autonomous dragon enemy that moves randomly through the maze.
 * A dragon maintains a current direction (north, south, east, or west). It
 * continues walking in that direction until the next cell would be a wall or is
 * outside the level bounds. When blocked, the dragon selects a new valid
 * direction at random from all available open neighboring cells.
 */
public class Dragon extends Sprite {
    private int dirX;
    private int dirY;
    private final Random rnd = new Random();

    /**
     * Creates a new dragon positioned on the grid.
     *
     * @param x      initial grid X position
     * @param y      initial grid Y position
     * @param width  sprite width in pixels (unused directly for drawing)
     * @param height sprite height in pixels (unused directly for drawing)
     */
    public Dragon(int x, int y, int width, int height) {
        super(x, y, width, height, null);
        dirX = 0;
        dirY = 0;
        chooseNewDirection();
    }
    
    /**
     * Randomly selects one of the four cardinal directions (left, right, up,
     * down) and assigns it as the dragon's new movement direction.
     */
    private void chooseNewDirection() {
        int r = rnd.nextInt(4);
        switch (r) {
            case 0: dirX = 1; dirY = 0; break;
            case 1: dirX = -1; dirY = 0; break;
            case 2: dirX = 0; dirY = 1; break;
            case 3: dirX = 0; dirY = -1; break;
        }
    }
    /**
     * Updates the dragon’s position. The dragon attempts to move one tile in
     * its current direction. If that movement is blocked by a wall or the level
     * boundary, it chooses a new direction from the list of all adjacent
     * walkable cells. If no adjacent cells are walkable, the dragon becomes
     * temporarily immobile.
     *
     * @param level the level used for collision checks
     */
    public void update(Level level) {
        int nx = x + dirX;
        int ny = y + dirY;
        if (nx < 0 || ny < 0 || nx >= level.getCols() || ny >= level.getRows() || level.isWall(nx, ny)) {
            List<int[]> candidates = new ArrayList<>();
            int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
            for (int[] d : dirs) {
                int tx = x + d[0];
                int ty = y + d[1];
                if (tx >= 0 && ty >= 0 && tx < level.getCols() && ty < level.getRows() && !level.isWall(tx, ty)) {
                    candidates.add(d);
                }
            }
            if (candidates.isEmpty()) {
                dirX = 0; dirY = 0; 
            } else {
                int[] pick = candidates.get(rnd.nextInt(candidates.size()));
                dirX = pick[0];
                dirY = pick[1];
            }
        } else {
            x = nx;
            y = ny;
        }
    }
    
    /**
     * Renders the dragon as a red circle inside its current grid tile.
     *
     * @param g        graphics context used for drawing
     * @param cellSize size of one grid cell in pixels
     * @param offsetX  horizontal pixel offset for the maze drawing area
     * @param offsetY  vertical pixel offset for the maze drawing area
     */
    public void draw(Graphics g, int cellSize, int offsetX, int offsetY) {
        int px = offsetX + x * cellSize;
        int py = offsetY + y * cellSize;
        g.setColor(Color.RED);
        g.fillOval(px + 2, py + 2, cellSize - 4, cellSize - 4);
    }
}
