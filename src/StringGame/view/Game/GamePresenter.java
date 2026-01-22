package StringGame.view.Game;

import StringGame.model.GameModel;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.util.Duration;

public class GamePresenter {

    private final GameView view;
    private final GameModel model;
    private int countdownCounter;

    public GamePresenter(GameView view) {
        this.view = view;
        this.model = new GameModel();
        initializeGame();
        addEventHandlers();
    }

    private void initializeGame() {
        model.resetGame();
        view.getGameString().setText("");
        updateScore();
        startCountdown();
    }

    private void startCountdown() {
        countdownCounter = 3;

        Timeline countdownTimeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    countdownCounter--;
                    view.getAnimationText().setText(String.valueOf(countdownCounter));
                })
        );

        countdownTimeline.setCycleCount(3);
        countdownTimeline.setOnFinished(e -> {
            view.getAnimationText().setText("");
            view.getGameString().setText(model.getCurrentWord());
            startGameLoop();
        });

        countdownTimeline.play();
    }

    private void startGameLoop() {
        Timeline gameTimeline = new Timeline();

        KeyFrame keyFrame = new KeyFrame(Duration.seconds(1), e -> {
            view.getTimerText().setText(formatTime(model.getTimeLeft()));

            if (model.isGameOver()) {
                gameTimeline.stop();
                endGame();
                return;
            }

            model.tick();
        });

        gameTimeline.getKeyFrames().add(keyFrame);
        gameTimeline.setCycleCount(Timeline.INDEFINITE);
        gameTimeline.play();
    }

    private void addEventHandlers() {
        view.getTextField().setOnAction(event -> {
            String input = view.getTextField().getText();
            view.getTextField().clear();

            model.handleInput(input);

            updateScore();
            view.getGameString().setText(model.getCurrentWord());
        });
    }

    private void updateScore() {
        view.getScore().setText("Score: " + model.getScore());
    }

    private void endGame() {
        view.getScore().setText("");

        Platform.runLater(() -> view.showEndGame(model.getScore(), choice -> {
            if (choice.equals("playAgain")) {
                initializeGame();
            } else if (choice.equals("exit")) {
                view.goToMainMenu();
            }
        }));
    }

    private String formatTime(int seconds) {
        int min = seconds / 60;
        int sec = seconds % 60;
        return String.format("%02d:%02d", min, sec);
    }
}
