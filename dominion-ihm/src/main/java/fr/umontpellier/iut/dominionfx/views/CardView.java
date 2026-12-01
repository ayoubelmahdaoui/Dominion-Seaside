package fr.umontpellier.iut.dominionfx.views;


import fr.umontpellier.iut.dominionfx.ICard;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import java.io.IOException;
import javafx.scene.image.Image;
/**
 * Cette classe représente la vue d'une carte.
 */
public class CardView extends VBox {

    protected ICard card;
    private PauseTransition hoverTimer;

    @FXML
    private ImageView cardImage;

    public CardView(ICard card) {

        this.card = card;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/CardView.fxml"));
            loader.setRoot(this);
            loader.setController(this);
            loader.load();

            String imageChemin = "/images/cards/" + card.getName().replace(" ", "") + ".jpg";

            Image image = new Image(getClass().getResourceAsStream(imageChemin));

            cardImage.setImage(image);

            setOnMouseEntered(e -> {
                setScaleX(1.05);
                setScaleY(1.05);
            });

            setOnMouseExited(e -> {
                setScaleX(1);
                setScaleY(1);
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}