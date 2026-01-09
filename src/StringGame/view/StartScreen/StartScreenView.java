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
    private Button settingsButton;
    private StackPane stackPane;
    private Text stringGame;
    private VBox buttonBox;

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

        settingsButton = new Button("Settings");
        settingsButton.getStyleClass().add("settings");

        stringGame = new Text("String Game");
        stringGame.getStyleClass().add("string");

        buttonBox = new VBox();

        stackPane = new StackPane();
    }

    private void layoutNodes() {

        buttonBox.getChildren().addAll(playButton,settingsButton,exitButton);

        stackPane.getChildren().addAll(stringGame,buttonBox);

        StackPane.setAlignment(stringGame,Pos.TOP_CENTER);
        StackPane.setMargin(stringGame,new Insets(50,0,0,0));

        buttonBox.setSpacing(50);
        buttonBox.setAlignment(Pos.BOTTOM_CENTER);

        StackPane.setMargin(buttonBox,new Insets(0,0,100,0));

        setCenter(stackPane);
        setBackground(Background.fill(Color.rgb(25,25,27)));
    }

    Button getPlayButton() {
        return playButton;
    }

    Button getExitButton() {
        return exitButton;
    }

    Button getSettingsButton() {
        return settingsButton;
    }
}
