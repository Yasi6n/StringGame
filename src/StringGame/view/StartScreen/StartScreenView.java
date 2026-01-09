package StringGame.view.StartScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

import java.util.Objects;

public class StartScreenView extends BorderPane {
    private Button playButton;
    private Button exitButton;
    private StackPane stackPane;
    private Text stringGame;

    public StartScreenView() {
        initialiseNodes();
        layoutNodes();

        String css = Objects.requireNonNull(getClass().getResource("/css/main.css")).toExternalForm();
        this.getStylesheets().add(css);
    }

    private void initialiseNodes() {
        playButton = new Button("Play");
        playButton.getStyleClass().add("play-button");

        exitButton = new Button("Exit");
        exitButton.getStyleClass().add("exit-button");

        stringGame = new Text("String Game");
        stringGame.getStyleClass().add("string");

        stackPane = new StackPane();
    }

    private void layoutNodes() {

        stackPane.getChildren().addAll(stringGame,playButton,exitButton);

        StackPane.setAlignment(stringGame,Pos.TOP_CENTER);
        StackPane.setAlignment(playButton, Pos.CENTER);
        StackPane.setAlignment(exitButton, Pos.BOTTOM_CENTER);

        StackPane.setMargin(playButton,new Insets(200,0,200,0));
        StackPane.setMargin(exitButton,new Insets(200,0,200,0));

        setCenter(stackPane);
        setBackground(Background.fill(Color.rgb(25,25,27)));
    }

    Button getPlayButton() {
        return playButton;
    }

    Button getExitButton() {
        return exitButton;
    }
}
