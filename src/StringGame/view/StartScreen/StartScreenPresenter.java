package StringGame.view.StartScreen;

import StringGame.view.SettingsScreen.SettingsScreenPresenter;
import StringGame.view.SettingsScreen.SettingsScreenView;
import javafx.scene.Scene;
import javafx.stage.Stage;
import StringGame.view.Game.GamePresenter;
import StringGame.view.Game.GameView;

public class StartScreenPresenter {
    private final StartScreenView view;

    public StartScreenPresenter(StartScreenView view) {
        this.view = view;
        addEventHandlers();
    }

    private void addEventHandlers() {
        view.getPlayButton().setOnAction(actionEvent -> {
            GameView gameView = new GameView();
            new GamePresenter(gameView);

            Stage currentStage = (Stage) view.getScene().getWindow();
            currentStage.setScene(new Scene(gameView));
            currentStage.setFullScreen(true);
        });

        view.getSettingsButton().setOnAction(actionEvent -> {
            SettingsScreenView settingsScreenView = new SettingsScreenView();
            new SettingsScreenPresenter(settingsScreenView);

            Stage currentStage = (Stage) view.getScene().getWindow();
            currentStage.setScene(new Scene(settingsScreenView));
            currentStage.setFullScreen(true);
        });

        view.getExitButton().setOnAction(actionEvent -> {
            System.out.println("See you next time!");
            System.exit(0);
        });
    }
}
