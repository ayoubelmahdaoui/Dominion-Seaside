package fr.umontpellier.iut.dominionfx.views;

import fr.umontpellier.iut.dominionfx.ICard;
import fr.umontpellier.iut.dominionfx.IGame;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.collections.ListChangeListener;
import java.io.IOException;

public class TemporaryCardsView extends HBox {

    private IGame game;

    @FXML
    private HBox temporaryCardsPane;


    public TemporaryCardsView() {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/TemporaryCardsView.fxml"));

            loader.setRoot(this);
            loader.setController(this);

            loader.load();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void bindGame(IGame game) {
        this.game = game;

        game.temporaryCardsProperty().addListener(
                temporaryCardsListener
        );

        refreshTemporaryCards();
    }

    public void refreshTemporaryCards() {
        temporaryCardsPane.getChildren().clear();

        for (ICard card : game.temporaryCardsProperty()) {
            temporaryCardsPane.getChildren().add(createTemporaryCardNode(card));
        }
    }

    public Node createTemporaryCardNode(ICard card) {
        CardView cardView = new CardView(card);
        cardView.setOnMouseClicked(e -> game.temporaryCardWasChosen(card.getName()));
        return cardView;
    }
    private final ListChangeListener<ICard> temporaryCardsListener =
            change -> refreshTemporaryCards();
}
