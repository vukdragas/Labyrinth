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

/**
 * Represents the player character, controlled manually by keyboard input
 * (typically using the WASD keys). The player occupies a single grid cell and
 * moves exactly one tile per key press. Movement is only applied when the
 * target cell is within bounds and not a wall.
 *
 */
public class Player extends Sprite {
    /**
     * Creates a new player positioned at the given grid coordinates.
     *
     * @param x      initial grid X position
     * @param y      initial grid Y position
     * @param width  sprite width in pixels (not used directly for drawing)
     * @param height sprite height in pixels (not used directly for drawing)
     */
    public Player(int x, int y, int width, int height) {
        super(x, y, width, height, null);
    }
    
    /**
     * Attempts to move the player by the given delta values. Movement succeeds
     * only if the destination cell is inside the level boundaries and is not a wall.
     * If the tile is blocked, the player remains in place.
     *
     * @param dx    change in x-direction (−1, 0, or +1)
     * @param dy    change in y-direction (−1, 0, or +1)
     * @param level the level used for collision checks
     */
    public void moveIfPossible(int dx, int dy, Level level) {
        int nx = x + dx;
        int ny = y + dy;
        if (nx >= 0 && ny >= 0 && nx < level.getCols() && ny < level.getRows() && !level.isWall(nx, ny)) {
            x = nx;
            y = ny;
        }
    }
    
    /**
     * Renders the player as a blue circle at its current grid position.
     *
     * @param g        the graphics context
     * @param cellSize size of one grid tile in pixels
     * @param offsetX  horizontal pixel offset for drawing
     * @param offsetY  vertical pixel offset for drawing
     */
    public void draw(Graphics g, int cellSize, int offsetX, int offsetY) {
        int px = offsetX + x * cellSize;
        int py = offsetY + y * cellSize;
        g.setColor(Color.BLUE);
        g.fillOval(px + 2, py + 2, cellSize - 4, cellSize - 4);
    }
}
