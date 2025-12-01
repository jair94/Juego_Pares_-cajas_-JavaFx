package test.application;

import application.logic.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Game class.
 * This class tests the functionality of the Game class, ensuring that the game logic works as expected.
 */
class GameTest {

    private Game game;

    /**
     * Sets up the test environment before each test.
     * This method initializes a new Game object before each test is run.
     */
    @BeforeEach
    void setUp() {
        game = new Game();
    }

    /**
     * Tests the initial state of the game.
     * This test verifies that a new game starts with 0 matches and 0 errors.
     */
    @Test
    void testInitialState() {
        assertEquals(0, game.getMatches());
        assertEquals(0, game.getErrors());
    }

    /**
     * Tests the addMatch method.
     * This test verifies that the addMatch method correctly increments the number of matches.
     */
    @Test
    void testAddMatch() {
        game.addMatch();
        assertEquals(1, game.getMatches());
    }

    /**
     * Tests the addError method.
     * This test verifies that the addError method correctly increments the number of errors.
     */
    @Test
    void testAddError() {
        game.addError();
        assertEquals(1, game.getErrors());
    }

    /**
     * Tests the isGameOver method.
     * This test verifies that the isGameOver method returns false when the game has not reached the maximum number of matches,
     * and true when it has.
     */
    @Test
    void testIsGameOver() {
        assertFalse(game.isGameOver());
        for (int i = 0; i < 5; i++) {
            game.addMatch();
        }
        assertTrue(game.isGameOver());
    }
}