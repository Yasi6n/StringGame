package StringGame.model;

import java.util.Random;

public class GameModel {
    private int score;
    private int timeLeft;
    private int wordLength;
    private int balancing;
    private String currentWord;

    private final Random random = new Random();
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final int GAME_DURATION = 60;

    public GameModel() {
        resetGame();
    }

    public void resetGame() {
        score = 0;
        timeLeft = GAME_DURATION;
        wordLength = 3;
        balancing = 0;
        generateNewString();
    }

    public void tick() {
        timeLeft--;
    }

    public boolean isGameOver() {
        return timeLeft < 0;
    }

    public int getTimeLeft() {
        return timeLeft;
    }

    public int getScore() {
        return score;
    }

    public String getCurrentWord() {
        return currentWord;
    }

    public void handleInput(String input) {
        if (input.equals(currentWord)) {
            score += currentWord.length();
        } else {
            score -= 1;
        }

        balancing++;
        generateNewString();
    }

    private void generateNewString() {
        if (balancing > 2) {
            wordLength++;
            balancing = 0;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < wordLength; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }

        currentWord = sb.toString();
    }
}
