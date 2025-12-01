package application;

import application.ui.BoardView;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends Application {
    @Override
    public void start(Stage stage) {
        BoardView view = new BoardView();
        Scene scene = new Scene(view.getRoot(), 600, 600);
        stage.setScene(scene);
        stage.setTitle("MATching Game");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}