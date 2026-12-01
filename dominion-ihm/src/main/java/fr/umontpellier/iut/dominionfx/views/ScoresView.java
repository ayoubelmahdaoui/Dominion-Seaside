package fr.umontpellier.iut.dominionfx.views;

import fr.umontpellier.iut.dominionfx.IGame;
import fr.umontpellier.iut.dominionfx.IPlayer;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import java.io.IOException;

/**
 * Cette classe définit les éléments à afficher lorsque la partie est terminée.
 * Elle peut proposer de recommencer une nouvelle partie.
 */
public class ScoresView extends VBox {

    private IGame game;

    @FXML
    private VBox scoresPane;

    public ScoresView() {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/ScoreView.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void bindGame(IGame game) {
        this.game = game;
        refreshScores();
    }

    public void refreshScores() {

        scoresPane.getChildren().clear();

        for (IPlayer player : game.getPlayers()) {

            Label label = new Label(player.getName() + " : " + player.getVictoryPoints()+ " PV");

            scoresPane.getChildren().add(label);
        }
    }
}