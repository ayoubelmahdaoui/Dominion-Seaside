package fr.umontpellier.iut.dominionfx.views;

import fr.umontpellier.iut.dominionfx.IGame;
import fr.umontpellier.iut.dominionfx.mechanics.SupplyPile;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class SupplyView extends VBox {
    private IGame game;

    @FXML
    private TilePane supplyPane;

    public SupplyView() {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/SupplyView.fxml"));

            loader.setRoot(this);
            loader.setController(this);
            loader.load();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void bindGame(IGame game) {
        this.game = game;
        refreshSupply();
    }

    public void refreshSupply() {
        supplyPane.getChildren().clear();

        for (SupplyPile pile : game.getSupplyPiles()) {
            if (!pile.isEmpty()) {
                supplyPane.getChildren().add(createSupplyNode(pile)                );
            }
        }
    }

    public Node createSupplyNode(SupplyPile pile) {
        CardView cardView = new CardView(pile.getLast());
        Label countLabel = new Label(String.valueOf(pile.size()));
        countLabel.getStyleClass().add("pile-count");
        cardView.setOnMouseClicked(e -> game.supplyCardWasChosen(pile.getName()));
        StackPane stackPane = new StackPane();
        stackPane.getChildren().add(cardView);
        stackPane.getChildren().add(countLabel);

        stackPane.setOnMouseEntered(e -> {
            stackPane.setScaleX(1.05);
            stackPane.setScaleY(1.05);
        });

        stackPane.setOnMouseExited(e -> {
            stackPane.setScaleX(1);
            stackPane.setScaleY(1);
        });

        StackPane.setAlignment(countLabel, Pos.BOTTOM_RIGHT);
        return stackPane;
    }
}
