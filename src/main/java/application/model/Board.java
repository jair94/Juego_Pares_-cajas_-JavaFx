package application.model;

import java.util.*;

/**
 * Representa el tablero del juego (5x5 = 25 cartas).
 * Contiene 5 parejas: (imagen-palabra) y 15 comodines.
 */
public class Board {

    private final List<Card> cards = new ArrayList<>();
    private final Map<String, String> pairs = new HashMap<>(); // mapa de equivalencias
    private int turns = 0;
    private int matches = 0;
    private int errors = 0;

    /**
     * Crea el tablero mezclando cartas:
     * 5 imágenes
     * 5 palabras
     * 15 comodines
     */
    public Board(List<String> images, List<String> words) {

        // Crear parejas imagen - palabra
        for (int i = 0; i < 5; i++) {
            String img = images.get(i);
            String word = words.get(i);

            cards.add(new Card(img));   // carta imagen
            cards.add(new Card(word));  // carta palabra

            // Guardar relación en ambos sentidos
            pairs.put(img, word);
            pairs.put(word, img);
        }

        // Agregar 15 comodines
        for (int i = 0; i < 15; i++) {
            cards.add(new Card("COMODIN"));
        }

        // Mezclar tablero completo
        Collections.shuffle(cards);
    }

    /**
     * Obtiene la carta en la posición dada
     */
    public Card getCard(int index) {
        return cards.get(index);
    }

    /**
     * Devuelve todas las cartas
     */
    public List<Card> getCards() {
        return cards;
    }

    /**
     * Verifica si dos posiciones hacen pareja.
     * - Imagen debe coincidir con palabra (según el mapa)
     * - No cuentan los comodines
     */
    public boolean checkMatch(int idx1, int idx2) {
        turns++;

        Card c1 = cards.get(idx1);
        Card c2 = cards.get(idx2);

        // Si son comodines → error automático
        if (c1.getValue().equals("COMODIN") || c2.getValue().equals("COMODIN")) {
            errors++;
            return false;
        }

        // Verificar si son pareja según el mapa
        String expected = pairs.get(c1.getValue());
        if (expected != null && expected.equals(c2.getValue())) {
            matches++;
            return true;
        }

        errors++;
        return false;
    }

    public int getTurns() {
        return turns;
    }

    public int getMatches() {
        return matches;
    }

    public int getErrors() {
        return errors;
    }

    public boolean isGameFinished() {
        return matches == 5;
    }
}
