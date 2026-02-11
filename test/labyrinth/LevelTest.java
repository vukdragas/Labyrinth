/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package labyrinth;

import java.awt.Graphics;
import java.io.File;
import java.io.IOException;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author wolfd
 */
public class LevelTest {
    
    public LevelTest() {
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
     * Test of loadFromFile method, of class Level.
     */
    @Test
    public void testLoadFromFile() throws Exception {
        System.out.println("loadFromFile");
        File f = new File("data/levels/level01.txt");
        Level l = new Level();
        try{
            l.loadFromFile(f);
            assertEquals(l.getRows(), l.getRows());
        }
        catch(IOException e){
            fail("The test case failed.");
        }
    }
    /**
     * Test of isWall method, of class Level.
     */
    @Test
    public void testIsWall() {
        System.out.println("isWall");
        File f = new File("data/levels/level01.txt");
        Level l = new Level();
        try{
            l.loadFromFile(f);
        }
        catch(IOException e){
            e.printStackTrace();
        }
        assertEquals(true,l.isWall(0, 0));
    }
    
}
