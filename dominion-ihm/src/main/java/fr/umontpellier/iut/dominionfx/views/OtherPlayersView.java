package fr.umontpellier.iut.dominionfx.views;

import fr.umontpellier.iut.dominionfx.ICard;
import fr.umontpellier.iut.dominionfx.IGame;
import fr.umontpellier.iut.dominionfx.IPlayer;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Cette classe présente les éléments des joueurs autres que le joueur courant,
 * en cachant ceux que le joueur courant n'a pas à connaitre.
 * On y définit les bindings sur le joueur courant, ainsi que le listener à exécuter lorsque ce joueur change
 */
public class OtherPlayersView extends VBox {

    private IGame game;

    @FXML
    private VBox playersContainer;

    public OtherPlayersView() {

        try {

            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/OtherPlayersView.fxml"));

            loader.setRoot(this);
            loader.setController(this);

            loader.load();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void bindGame(IGame game) {

        this.game = game;
        game.currentPlayerProperty().addListener(
                (observable, oldValue, newValue) ->
                        refreshPlayers());
        refreshPlayers();
    }

    public void refreshPlayers() {
        playersContainer.getChildren().clear();

        for (IPlayer p : game.getPlayers()) {
            if (p != game.currentPlayerProperty().get()) {

                VBox playerBox = new VBox(4);
                playerBox.getStyleClass().add("other-player-box");

                Label name = new Label(p.getName());
                Label pv = new Label("PV : " + p.getVictoryPoints());
                Label hand = new Label("Main : " + p.getHand().size());

                playerBox.getChildren().addAll(name, pv, hand);
                playersContainer.getChildren().add(playerBox);
            }
        }
    }
}