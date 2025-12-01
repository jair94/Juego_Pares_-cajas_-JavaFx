package application.ui;

import application.logic.Game;
import application.model.Board;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.util.Arrays;
import java.util.List;

/**
 * Vista gráfica del tablero 5x5.
 */
public class BoardView {

    private VBox root;
    private GridPane grid;
    private Board board;
    private Game game;
    private Button firstBtn = null;
    private int firstIndex = -1;

    public BoardView() {
        List<String> images = Arrays.asList("Dog", "Cat", "Sun", "Tree", "Car");
        List<String> words = Arrays.asList("Perro", "Gato", "Sol", "Árbol", "Carro");

        board = new Board(images, words);
        setGame(new Game());

        createUI();
    }

    private void createUI() {
        root = new VBox();
        root.setAlignment(Pos.CENTER);

        grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        for (int i = 0; i < 25; i++) {
            Button btn = new Button("?");
            btn.setMinSize(80, 80);
            int index = i;

            btn.setOnAction(e -> {
                btn.setText(board.getCard(index).getValue());

                if (firstBtn == null) {
                    // Primera carta seleccionada
                    firstBtn = btn;
                    firstIndex = index;
                } else {
                    // Segunda carta seleccionada
                    boolean match = board.checkMatch(firstIndex, index);

                    if (!match) {
                        // Esperar un poco antes de ocultar
                        javafx.animation.PauseTransition pause = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(1));
                        Button secondBtn = btn; // guardar referencia local

                        pause.setOnFinished(ev -> {
                            firstBtn.setText("?");
                            secondBtn.setText("?");
                            // Reset selección SOLO aquí
                            firstBtn = null;
                            firstIndex = -1;
                        });
                        pause.play();
                    } else {
                        // Si hay match, se quedan abiertas
                        firstBtn = null;
                        firstIndex = -1;
                    }
                }
            });



            grid.add(btn, i % 5, i / 5);
        }

        root.getChildren().add(grid);
    }

    public VBox getRoot() {
        return root;
    }

	public Game getGame() {
		return game;
	}

	public void setGame(Game game) {
		this.game = game;
	}
}