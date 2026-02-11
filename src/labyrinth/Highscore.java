/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinth;

/**
 *
 * @author wolfd
 */

import java.sql.Timestamp;

/**
* Immutable data class representing a single highscore entry.
*/
public class Highscore {
    private final String name;
    private final int solved;
    private final long timeMs;
    private final Timestamp createdAt;

    /**
    * Creates a new immutable highscore entry representation.
    *
    * @param name      player's name
    * @param solved    number of puzzles solved
    * @param timeMs    completion time in milliseconds
    * @param createdAt timestamp when the entry was inserted
    */
    public Highscore(String name, int solved, long timeMs, Timestamp createdAt) {
        this.name = name;
        this.solved = solved;
        this.timeMs = timeMs;
        this.createdAt = createdAt;
    }

    public String getName() {
        return name;
    }

    public int getSolved() {
        return solved;
    }

    public long getTimeMs() {
        return timeMs;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    
    
    
}