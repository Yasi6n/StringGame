package StringGame.view.Game;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.util.Duration;

import java.util.Random;

public class GamePresenter {
    private final GameView view;
    private int counter;
    Random random = new Random();
    private int wordCount = 3;
    private String word;
    private int score;
    private int balancing = 0;

    public GamePresenter(GameView view){
        this.view = view;
        initalizeGame();
        addEventHandlers();
    }

    private void initalizeGame() {
        view.getGameString().setText("");
        score = 0;
        updateScore(score);
        counter = 3;
        Timeline countdownTimeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    counter--;
                    view.getAnimationText().setText(String.valueOf(counter));
                })
        );

        countdownTimeline.setCycleCount(3);
        countdownTimeline.setOnFinished(e -> {
            view.getAnimationText().setText("");
            startGameLoop();
            generateNewString(balancing);
        });

        countdownTimeline.play();
    }

    private void startGameLoop() {
        final int gameDurationSeconds = 60;
        counter = gameDurationSeconds;

        Timeline gameTimeline = new Timeline();

        KeyFrame keyFrame = new KeyFrame(Duration.seconds(1), e -> {
            view.getTimerText().setText(formatTime(counter));

            if (counter <= 0) {
                gameTimeline.stop();
                endGame();
            }
            counter--;
        });

        gameTimeline.getKeyFrames().add(keyFrame);
        gameTimeline.setCycleCount(Timeline.INDEFINITE);
        gameTimeline.play();
    }

    private void generateNewString(int wordTimes){
        StringBuilder sb = new StringBuilder();
        String characters = "abcdefghijklmnopqrstuvwxyz";

        if (wordTimes>2){
            wordCount++;
            balancing=0;
        }

        for(int i=wordCount;i > 0;i--){
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }

        word = sb.toString();
        view.getGameString().setText(word);
    }

    private String formatTime(int seconds) {
        int min = seconds / 60;
        int sec = seconds % 60;
        return String.format("%02d:%02d", min, sec);
    }

    private void endGame() {
        view.getScore().setText("");
        Platform.runLater(() -> {
            view.showEndGame(score, choice -> {
                if (choice.equals("playAgain")) {
                    initalizeGame();
                } else if (choice.equals("exit")) {
                    view.goToMainMenu();
                }
            });
        });
    }

    private void addEventHandlers() {
        view.getTextField().setOnAction(event->{
            String input = view.getTextField().getText();
            view.getTextField().clear();

            if (input.equals(word)){
                score += word.length();
            }else {
                score -= 1;
            }
            updateScore(score);

            balancing++;

            generateNewString(balancing);
        });
    }

    private void updateScore(int score) {
        view.getScore().setText("Score: "+ score);
    }
}
