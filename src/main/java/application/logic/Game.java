package application.logic;

/**
 * Maneja la lógica del juego:
 * aciertos, errores, tiempo y estado.
 */
public class Game {

    /** Número de parejas correctas. */
    private int matches;

    /** Número de errores cometidos. */
    private int errors;

    /** Tiempo inicial del juego. */
    private long startTime;

    /** Inicia un juego nuevo. */
    public Game() {
        this.matches = 0;
        this.errors = 0;
        this.startTime = System.currentTimeMillis();
    }

    /**
     * Registra un acierto.
     */
    public void addMatch() {
        matches++;
    }

    /**
     * Registra un error.
     */
    public void addError() {
        errors++;
    }

    /**
     * @return true si ya se completaron las 5 parejas
     */
    public boolean isGameOver() {
        return matches == 5;
    }

    /**
     * @return tiempo transcurrido en segundos
     */
    public long getTimeElapsed() {
        return (System.currentTimeMillis() - startTime) / 1000;
    }

    public int getMatches() {
        return matches;
    }

    public int getErrors() {
        return errors;
    }
}