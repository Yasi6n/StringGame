package StringGame.view.Game;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import StringGame.view.StartScreen.StartScreenPresenter;
import StringGame.view.StartScreen.StartScreenView;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

public class GameView extends Pane {

    private Text animationText;
    private BorderPane borderPane;
    private Text timerText;
    private VBox centerBox;
    private Text gameString;
    private TextField textField;
    private StackPane stackPane;
    private Text score;

    public GameView() {
        initialiseNodes();
        layoutNodes();

        String css = Objects.requireNonNull(getClass().getResource("/css/game.css")).toExternalForm();
        this.getStylesheets().add(css);
    }

    private void initialiseNodes() {

        animationText = new Text("3");
        animationText.getStyleClass().add("animation");

        timerText = new Text("01:00");
        timerText.getStyleClass().add("timer");

        gameString = new Text("");
        gameString.getStyleClass().add("word");

        textField = new TextField();
        textField.getStyleClass().add("input");

        score = new Text("Score: " + 0);
        score.getStyleClass().add("score");

        centerBox = new VBox();

        borderPane = new BorderPane();

        stackPane = new StackPane();
    }

    private void layoutNodes() {

        textField.prefWidthProperty().bind(this.widthProperty().multiply(0.5));
        textField.maxWidthProperty().bind(this.widthProperty().multiply(0.5));
        textField.prefHeightProperty().bind(this.widthProperty().multiply(0.125));
        textField.maxHeightProperty().bind(this.widthProperty().multiply(0.125));

        getChildren().add(borderPane);
        centerBox.getChildren().addAll(gameString,animationText,textField);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setSpacing(100);

        stackPane.getChildren().add(centerBox);
        stackPane.setAlignment(Pos.CENTER);

        stackPane.getChildren().add(timerText);
        StackPane.setAlignment(timerText,Pos.BOTTOM_LEFT);

        stackPane.getChildren().add(score);
        StackPane.setAlignment(score, Pos.BOTTOM_RIGHT);



        borderPane.prefWidthProperty().bind(widthProperty());
        borderPane.prefHeightProperty().bind(heightProperty());

        setBackground(Background.fill(Color.rgb(25,25,27)));


        borderPane.setCenter(stackPane);
    }

    void showEndGame(int finalScore, Consumer<String> callback){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setGraphic(null);
        alert.setTitle("Game Over");
        alert.setHeaderText("Final Score: " + finalScore);

        Image icon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/img/string.png")));
        Stage alertStage = (Stage) alert.getDialogPane().getScene().getWindow();
        alertStage.getIcons().add(icon);

        alert.getDialogPane().getStylesheets().add(Objects.requireNonNull(getClass().getResource("/css/game.css")).toExternalForm());
        alert.getDialogPane().getStyleClass().add("alert");

        ButtonType playAgain = new ButtonType("Play Again");
        ButtonType exitToMenu = new ButtonType("Exit to Main Menu");

        alert.getButtonTypes().setAll(playAgain, exitToMenu);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            if (result.get() == playAgain) {
                callback.accept("playAgain");
            } else if (result.get() == exitToMenu) {
                callback.accept("exit");
            }
        }
    }

    void goToMainMenu() {
        StartScreenView startScreenView = new StartScreenView();
        new StartScreenPresenter(startScreenView);

        Stage currentStage = (Stage) this.getScene().getWindow();
        currentStage.setScene(new Scene(startScreenView));
        currentStage.setFullScreen(true);
    }

    Text getAnimationText() {
        return animationText;
    }

    Text getTimerText(){
        return timerText;
    }

    TextField getTextField(){
        return textField;
    }

    Text getGameString(){
        return gameString;
    }

    Text getScore() {
        return score;
    }
}
