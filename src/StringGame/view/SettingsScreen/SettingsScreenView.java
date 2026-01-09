package StringGame.view.SettingsScreen;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import java.util.Objects;

public class SettingsScreenView extends BorderPane {

    private StackPane stackPane;
    private Button backButton;

    public SettingsScreenView(){
        initialiseNodes();
        layoutNodes();

        String css = Objects.requireNonNull(getClass().getResource("/css/settings.css")).toExternalForm();
        this.getStylesheets().add(css);
    }

    private void initialiseNodes() {
        backButton = new Button("Back");
        backButton.getStyleClass().add("back");

        stackPane = new StackPane();
    }

    private void layoutNodes() {

        stackPane.getChildren().add(backButton);
        StackPane.setAlignment(backButton, Pos.BOTTOM_LEFT);

        setCenter(stackPane);
        setBackground(Background.fill(Color.rgb(25,25,27)));
    }

    Button getBackButton(){
        return backButton;
    }
}
