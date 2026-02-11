/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinth;

/**
 *
 * @author wolfd
 */

import javax.swing.Timer;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;

/**
 * The GameEngine class represents the central game panel responsible for
 * running the Labyrinth game. It handles:
 *
 */
public class GameEngine extends JPanel {
    private final int CELL_SIZE = 24;
    private final int VIEW_RADIUS = 3;
    private final int TIMER_MS = 50; 
    private List<File> levelFiles = new ArrayList<>();
    private int currentLevelIndex = 0;
    private Level level;
    private Player player;
    private Dragon dragon;
    private boolean running = false;
    private boolean paused = false;
    private Timer timer;
    private long startTime = 0L;
    private long elapsedWhenPaused = 0L;
    private int solvedCount = 0;
    private HighscoreDAO dao;

     /**
     * Constructs the game engine panel, prepares the visual settings,
     * loads level files, installs key bindings, starts the timer,
     * and initializes the first level.
     */
    public GameEngine() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        setFocusable(true);

        dao = new HighscoreDAO();

        prepareLevels();

        setLayout(new BorderLayout());
        setupKeyBindings();

        restartGame();

        timer = new Timer(TIMER_MS, e -> {
            repaint();
        });
        timer.start();
    }
    /**
     * Loads level files from data/levels, creating the directory if
     * missing. If any levels are missing, sample levels are auto-generated.
     */
    private void prepareLevels() {
        try {
            File dir = new File("data/levels");
            for (int i = 0; i < 10; i++) {
                File f = new File(dir, String.format("level%02d.txt", i));
                levelFiles.add(f);
            }
            for (File f : levelFiles) {
                if (!f.exists()) throw new IllegalArgumentException("Level files cannot be loaded");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    /**
     * Sets up WASD movement, restart (R), and pause (P) controls using Swing
     * key bindings. Movement triggers dragon updates and collision/goal checks.
     */
    private void setupKeyBindings() {
        InputMap im = getInputMap(WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke('w'), "up");
        im.put(KeyStroke.getKeyStroke('W'), "up");
        im.put(KeyStroke.getKeyStroke('s'), "down");
        im.put(KeyStroke.getKeyStroke('S'), "down");
        im.put(KeyStroke.getKeyStroke('a'), "left");
        im.put(KeyStroke.getKeyStroke('A'), "left");
        im.put(KeyStroke.getKeyStroke('d'), "right");
        im.put(KeyStroke.getKeyStroke('D'), "right");
        im.put(KeyStroke.getKeyStroke('R'), "restart");
        im.put(KeyStroke.getKeyStroke('r'), "restart");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, 0), "pause");

        am.put("up", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                player.moveIfPossible(0, -1, level);
                repaint();
                if (!paused && running) {
                    dragon.update(level);
                    if (isDragonNeighbor()) {
                        playerDied();
                    } else {
                    if (player.getGridX() == level.getCols() - 2 && player.getGridY() == 1) {
                        solvedCount++;
                        nextLevelOrWin();
                    }
                }
            }
            repaint();
            }
        });
        am.put("down", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                player.moveIfPossible(0, 1, level);
                repaint();
                if (!paused && running) {
                dragon.update(level);
                if (isDragonNeighbor()) {
                    playerDied();
                } else {
                    if (player.getGridX() == level.getCols() - 2 && player.getGridY() == 1) {
                        solvedCount++;
                        nextLevelOrWin();
                    }
                }
            }
            repaint();
            }
        });
        am.put("left", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                player.moveIfPossible(-1, 0, level);
                repaint();
                if (!paused && running) {
                dragon.update(level);
                if (isDragonNeighbor()) {
                    playerDied();
                } else {
                    if (player.getGridX() == level.getCols() - 2 && player.getGridY() == 1) {
                        solvedCount++;
                        nextLevelOrWin();
                    }
                }
            }
            repaint();
            }
        });
        am.put("right", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                player.moveIfPossible(1, 0, level);
                repaint();
                if (!paused && running) {
                dragon.update(level);
                if (isDragonNeighbor()) {
                    playerDied();
                } else {
                    if (player.getGridX() == level.getCols() - 2 && player.getGridY() == 1) {
                        solvedCount++;
                        nextLevelOrWin();
                    }
                }
            }
            repaint();
            }
        });
        am.put("restart", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                restartGame();
                
            }
        });
        am.put("pause", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                togglePause();
            }
        });
    }
    /**
     * Loads the level file at the specified index, initializes the player near
     * the bottom-left corner, and spawns  dragon at a random non-wall cell.
     *
     * @param index index of the level file to load
     */

    private void loadLevelFile(int index) {
        try {
            if (index < 0 || index >= levelFiles.size()) return;
            File f = levelFiles.get(index);
            level = new Level();
            level.loadFromFile(f);
            int px = 1;
            int py = level.getRows() - 2; 
            if (level.isWall(px, py)) {
                boolean found = false;
                for (int r = level.getRows() - 2; r >= 1; r--) {
                    if (!level.isWall(px, r)) { py = r; found = true; break; }
                }
                if (!found) { 
                    outer:
                    for (int r = level.getRows() - 1; r >= 0; r--) {
                        for (int c = 0; c < Math.min(5, level.getCols()); c++) {
                            if (!level.isWall(c, r)) { px = c; py = r; break outer; }
                        }
                    }
                }
            }
            player = new Player(px, py, CELL_SIZE, CELL_SIZE);
            Random rnd = new Random();
            int dx = 1, dy = 1;
            for (int tries = 0; tries < 1000; tries++) {
                int cx = rnd.nextInt(level.getCols());
                int cy = rnd.nextInt(level.getRows());
                if (!level.isWall(cx, cy) && !(cx == player.getGridX() && cy == player.getGridY())) {
                    dx = cx; dy = cy; break;
                }
            }
            dragon = new Dragon(dx, dy, CELL_SIZE, CELL_SIZE);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    /**
     * Determines whether the player is in the same or neighboring tile as the dragon.
     *
     * @return true if the dragon is adjacent enough to kill the player
     */
    private boolean isDragonNeighbor() {
        int dx = Math.abs(dragon.getGridX() - player.getGridX());
        int dy = Math.abs(dragon.getGridY() - player.getGridY());
        return (dx + dy) == 1 || (dx == 0 && dy == 0); 
    }
    /**
     * Called when the player is caught by the dragon. Shows a dialog,
     * records highscores, resets progress, and restarts the game.
     */
    private void playerDied() {
        running = false;
        long elapsed = System.currentTimeMillis() - startTime + elapsedWhenPaused;
        String name = JOptionPane.showInputDialog(this, "You died! Enter your name to save result:", "Game Over", JOptionPane.PLAIN_MESSAGE);
        if (name != null && !name.trim().isEmpty()) {
            dao.save(name.trim(), solvedCount, elapsed);
        }
        solvedCount = 0;
        restartGame();
    }
    /**
     * Advances to the next level if available; if all levels are completed,
     * displays win dialog, optionally saves the score, and resets the game.
     */
    private void nextLevelOrWin() {
        currentLevelIndex++;
        if (currentLevelIndex >= levelFiles.size()) {
            running = false;
            long elapsed = System.currentTimeMillis() - startTime + elapsedWhenPaused;
            JOptionPane.showMessageDialog(this, "You solved all labyrinths! Solved: " + solvedCount + "\nTime: " + (elapsed/1000.0) + "s");
            String name = JOptionPane.showInputDialog(this, "Enter name to save score (or cancel):", "Save Score", JOptionPane.PLAIN_MESSAGE);
            if (name != null && !name.trim().isEmpty()) {
                dao.save(name.trim(), solvedCount, elapsed);
            }
            currentLevelIndex = 0;
            solvedCount = 0;
        }
        loadLevelFile(currentLevelIndex);
    }
    /**
     * Restarts the game session from level 0, resets timers and counters,
     * and loads the first level.
     */
    public void restartGame() {
        currentLevelIndex = 0;
        solvedCount = 0;
        elapsedWhenPaused = 0L;
        loadLevelFile(currentLevelIndex);
        running = true;
        paused = false;
        startTime = System.currentTimeMillis();
    }
    
    /**
     * Toggles the pause state of the game, adjusting the time-tracking variables
     * so the timer excludes paused duration.
     */
    public void togglePause() {
        paused = !paused;
        if (paused) {
            elapsedWhenPaused += System.currentTimeMillis() - startTime;
        } else {
            startTime = System.currentTimeMillis();
        }
    }
    
    /**
     * Opens a dialog displaying the top 10 highscores retrieved from the database.
     */
    public void showHighscores() {
        List<Highscore> list = dao.top10();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s %-8s %-10s %-20s\n", "Name", "Solved", "Time(s)", "Date"));
        for (Highscore e : list) {
            sb.append(String.format("%-20s %-8d %-10.2f %-20s\n", e.getName(), e.getSolved(), e.getTimeMs() / 1000.0, e.getCreatedAt()));
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Highscores (top 10)", JOptionPane.INFORMATION_MESSAGE);
    }
    /**
     * Renders the level grid, player, dragon (if in view radius), goal marker,
     * and the HUD showing time, level, and solved count.
     *
     * @param g the graphics context for drawing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (level == null || player == null || dragon == null) return;

        int offsetX = 20;
        int offsetY = 20;

        level.draw(g, CELL_SIZE, offsetX, offsetY, player.getGridX(), player.getGridY(), VIEW_RADIUS);

        int goalX = level.getCols() - 2;
        int goalY = 1;
        int manGoal = Math.abs(goalX - player.getGridX()) + Math.abs(goalY - player.getGridY());
        if (manGoal <= VIEW_RADIUS) {
            int px = offsetX + goalX * CELL_SIZE;
            int py = offsetY + goalY * CELL_SIZE;
            g.setColor(Color.GREEN);
            g.fillRect(px + 4, py + 4, CELL_SIZE - 8, CELL_SIZE - 8);
        }

        int manD = Math.abs(dragon.getGridX() - player.getGridX()) + Math.abs(dragon.getGridY() - player.getGridY());
        if (manD <= VIEW_RADIUS) {
            dragon.draw(g, CELL_SIZE, offsetX, offsetY);
        }
        player.draw(g, CELL_SIZE, offsetX, offsetY);

        g.setColor(Color.WHITE);
        long elapsed = (System.currentTimeMillis() - startTime) + elapsedWhenPaused;
        if (paused) {
            elapsed = elapsedWhenPaused;
        }
        double elapsedSec = elapsed / 1000.0;
        g.drawString(String.format("Level: %d / %d    Solved: %d    Time: %.2f s    %s",
                currentLevelIndex + 1, levelFiles.size(), solvedCount, elapsedSec, paused ? "[PAUSED]" : ""),
                offsetX, offsetY + level.getRows() * CELL_SIZE + 20);

        g.drawString("Move: WASD    Pause: P    Restart: R    Menu: top bar", offsetX, offsetY + level.getRows() * CELL_SIZE + 38);
    }
}
