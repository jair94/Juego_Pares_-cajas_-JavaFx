package application.model;

public class Card {

    private final String value;   // imagen o palabra o comodín
    private boolean revealed;

    public Card(String value) {
        this.value = value;
        this.revealed = false;
    }

    public String getValue() {
        return value;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public void reveal() {
        revealed = true;
    }

    public void hide() {
        revealed = false;
    }
}