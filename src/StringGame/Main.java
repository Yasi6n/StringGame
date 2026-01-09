package StringGame;

import javafx.scene.image.Image;
import StringGame.view.StartScreen.StartScreenPresenter;
import StringGame.view.StartScreen.StartScreenView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class Main extends Application {

    public static void main(String[] args){launch(args);}

    @Override
    public void start(Stage primaryStage) {
        StartScreenView view = new StartScreenView();
        Image icon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/img/string.png")));

        primaryStage.setScene(new Scene(view));
        primaryStage.setFullScreen(true);
        primaryStage.setTitle("Random String Game");
        primaryStage.getIcons().add(icon);
        new StartScreenPresenter(view);
        primaryStage.show();
    }
}
