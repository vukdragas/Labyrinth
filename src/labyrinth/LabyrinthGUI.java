/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinth;

/**
 *
 * @author wolfd
 */

import javax.swing.*;
import java.awt.*;

/**
 * The LabyrinthGUI class represents the main graphical user interface
 * for the Labyrinth Escape game. It creates the primary application window,
 * initializes the GameEngine, and sets up the menu bar with actions
 * for restarting the game, viewing highscores, and exiting the application.
 *
 * The GUI is created upon instantiation of this class.
 */
public class LabyrinthGUI {
    private JFrame frame;
    private GameEngine engine;

    /**
     * Constructs a new LabyrinthGUI, initializes the game window,
     * sets up the menu bar, and displays the interface.
     */
    public LabyrinthGUI() {
        frame = new JFrame("Labyrinth Escape");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        engine = new GameEngine();
        frame.getContentPane().add(engine, BorderLayout.CENTER);

        createMenu();

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Creates the menu bar for the application, containing options to restart
     * the game, view highscores, and exit the program. Each menu item is
     * associated with an appropriate action in the GameEngine.
     */
    private void createMenu() {
        JMenuBar mb = new JMenuBar();
        JMenu game = new JMenu("Game");

        JMenuItem restart = new JMenuItem("Restart");
        restart.addActionListener(e -> engine.restartGame());

        JMenuItem highscores = new JMenuItem("Highscores");
        highscores.addActionListener(e -> engine.showHighscores());

        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));

        game.add(restart);
        game.add(highscores);
        game.addSeparator();
        game.add(exit);

        mb.add(game);
        frame.setJMenuBar(mb);
    }
}
