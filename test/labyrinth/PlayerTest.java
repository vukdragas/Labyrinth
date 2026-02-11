/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package labyrinth;

import java.awt.Graphics;
import java.io.File;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.IOException;


/**
 *
 * @author wolfd
 */
public class PlayerTest {
    
    public PlayerTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of moveIfPossible method, of class Player.
     */
    @Test
    public void testMoveIfPossible() {
        System.out.println("moveIfPossible");
        File f = new File("data/levels/level01.txt");
        Level l = new Level();
        try{
            l.loadFromFile(f);
        }
        catch(IOException e){
            e.printStackTrace();
        }
        Player p = new Player(1,1,24,24);
        p.moveIfPossible(1, 0, l);
        assertEquals(2, p.getGridX());

        
    }
    
}
