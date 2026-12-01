package fr.umontpellier.iut.dominionfx.views;

import fr.umontpellier.iut.dominionfx.ICard;
import fr.umontpellier.iut.dominionfx.IPlayer;
import javafx.beans.property.ObjectProperty;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Cette classe présente les éléments appartenant au joueur courant.
 * On y définit les bindings sur le joueur courant, ainsi que le listener à exécuter lorsque ce joueur change
 */
public class CurrentPlayerView extends VBox {

    private ObjectProperty<? extends IPlayer> currentPlayer;

    @FXML
    private Label playerName;

    @FXML
    private HBox handPane;

    @FXML
    private HBox inPlayPane;

    @FXML
    private Label actionsLabel;

    @FXML
    private Label buysLabel;

    @FXML
    private Label moneyLabel;

    @FXML
    private HBox answerPane;

    @FXML
    private Button yesButton;

    @FXML
    private Button noButton;

    @FXML
    private Button playTreasuresButton;

    public CurrentPlayerView() {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/CurrentPlayerView.fxml")
            );

            loader.setRoot(this);
            loader.setController(this);

            loader.load();
            playTreasuresButton.setOnAction(e -> currentPlayer.get().playTreasuresWasChosen());

            yesButton.setOnAction(e -> currentPlayer.get().answer("Yes"));

            noButton.setOnAction(e -> currentPlayer.get().answer("No"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void bindCurrentPlayer(ObjectProperty<? extends IPlayer> currentPlayerProperty) {
        currentPlayer = currentPlayerProperty;
        currentPlayer.addListener((observable, oldPlayer, newPlayer) -> {

            actionsLabel.textProperty().unbind();
            buysLabel.textProperty().unbind();
            moneyLabel.textProperty().unbind();
            answerPane.visibleProperty().unbind();

            if (oldPlayer != null) {
                oldPlayer.getHand().removeListener(handListener);
                oldPlayer.getInPlay().removeListener(inPlayListener);
            }
            if (newPlayer != null) {
                playerName.setText(newPlayer.getName());
                actionsLabel.textProperty().bind(newPlayer.numberOfActionsProperty().asString("Actions : %d"));
                buysLabel.textProperty().bind(newPlayer.numberOfBuysProperty().asString("Achats : %d"));
                moneyLabel.textProperty().bind(newPlayer.moneyProperty().asString("Argent : %d"));
                answerPane.visibleProperty().bind(newPlayer.waitForYesOrNoProperty());
                playTreasuresButton.disableProperty().bind(newPlayer.waitForYesOrNoProperty());
                newPlayer.getHand().addListener(handListener);
                newPlayer.getInPlay().addListener(inPlayListener);
                refreshHand();
                refreshInPlay();
            }
        });
    }

    public void refreshHand() {
        handPane.getChildren().clear();
        for (ICard card : currentPlayer.get().getHand()) {
            handPane.getChildren().add(createCardNodeInHand(card));
        }
    }

    public void refreshInPlay() {
        inPlayPane.getChildren().clear();
        if (currentPlayer.get() == null) {
            return;
        }

        for (ICard card : currentPlayer.get().getInPlay()) {
            inPlayPane.getChildren().add(createNodeInPlay(card));
        }
    }

    public Node createCardNodeInHand(ICard card) {

        CardView cardView = new CardView(card);
        cardView.setUserData(card);

        cardView.setOnMouseClicked(mouseEvent -> currentPlayer.getValue().cardInHandWasChosen(card.getName()));
        return cardView;
    }

    public Node createNodeInPlay(ICard card) {
        CardView cardView = new CardView(card);
        cardView.setDisable(true);
        cardView.setFocusTraversable(false);
        cardView.setUserData(card);
        return cardView;
    }



    private final ListChangeListener<ICard> handListener = change -> refreshHand();
    private final ListChangeListener<ICard> inPlayListener = change -> refreshInPlay();
}
