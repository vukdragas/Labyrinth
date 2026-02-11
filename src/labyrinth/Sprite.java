/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinth;

/**
 *
 * @author wolfd
 */
import java.awt.Image;
import java.awt.Rectangle;

/**
 * Base class for all drawable grid-based entities in the Labyrinth game.
 */
public class Sprite {
    protected int x; 
    protected int y; 
    protected int width;  
    protected int height;
    protected Image image;

    /**
     * Constructs a sprite located at a specific grid cell.
     *
     * @param x      initial grid X coordinate
     * @param y      initial grid Y coordinate
     * @param width  width in pixels for drawing (if using an image)
     * @param height height in pixels for drawing (if using an image)
     * @param image  optional image representing the sprite; may be null
     */
    public Sprite(int x, int y, int width, int height, Image image) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.image = image;
    }

    public Rectangle getBounds(int cellSize) {
        return new Rectangle(x * cellSize, y * cellSize, cellSize, cellSize);
    }

    public int getGridX() { return x; }
    public int getGridY() { return y; }
    public void setGridPos(int gx, int gy) { x = gx; y = gy; }
}
