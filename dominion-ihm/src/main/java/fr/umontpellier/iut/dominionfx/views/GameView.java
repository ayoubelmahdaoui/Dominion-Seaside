package fr.umontpellier.iut.dominionfx.views;

import fr.umontpellier.iut.dominionfx.IGame;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Cette classe correspond à la fenêtre principale de l'application.
 * Elle est initialisée avec une référence sur la partie en cours (Game).
 * On y définit les bindings sur les éléments internes qui peuvent changer
 * ainsi que les listeners à exécuter lorsque ces éléments changent.
 */
public class GameView extends HBox {

    private IGame game;

    @FXML
    private Label instruction;

    @FXML
    private Button skip;

    @FXML
    private CurrentPlayerView currentPlayerPane;

    @FXML
    private OtherPlayersView otherPlayersPane;

    @FXML
    private SupplyView supplyPane;

    @FXML
    private TemporaryCardsView temporaryCardsPane;

    @FXML
    private ScoresView scoresPane;

    public GameView(IGame game) {

        this.game = game;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/main.fxml"));

            loader.setRoot(this);
            loader.setController(this);

            loader.load();

            skip.setOnMouseClicked(defaultSkipHandler);

            createBindings();

            getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createBindings() {
        instruction.textProperty().bind(game.instructionProperty());
        currentPlayerPane.bindCurrentPlayer(game.currentPlayerProperty());
        otherPlayersPane.bindGame(game);
        supplyPane.bindGame(game);
        temporaryCardsPane.bindGame(game);
        game.gameOverProperty().addListener(
                (obs, oldValue, newValue) -> {
                    if (newValue) {
                        scoresPane.bindGame(game);
                        scoresPane.setVisible(true);
                    }
                }
        );
        game.currentPlayerProperty().addListener(
                (obs, oldP, newP) -> supplyPane.refreshSupply());
    }

    private EventHandler<? super MouseEvent>
            defaultSkipHandler =
            mouseEvent -> game.skipWasChosen();
}