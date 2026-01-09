package StringGame.view.SettingsScreen;

import StringGame.view.StartScreen.StartScreenPresenter;
import StringGame.view.StartScreen.StartScreenView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SettingsScreenPresenter {
    private final SettingsScreenView view;

    public SettingsScreenPresenter(SettingsScreenView view){
        this.view = view;
        addEventHandlers();
    }

    private void addEventHandlers(){
        view.getBackButton().setOnAction(actionEvent -> {
            StartScreenView startScreenView = new StartScreenView();
            new StartScreenPresenter(startScreenView);

            Stage currentStage = (Stage) view.getScene().getWindow();
            currentStage.setScene(new Scene(startScreenView));
            currentStage.setFullScreen(true);
        });
    }
}
