package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.Button;
import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.List;

/**
 * Carte Village indigène (Native Village)
 * <p>
 * +2 Actions
 * Choisissez : placez la carte du haut de votre pioche, face cachée, sur votre
 * plateau Village indigène (vous pouvez consulter ces cartes à tout moment);
 * ou prenez en main toutes les cartes du plateau.
 */
public class NativeVillage extends Card {
    public NativeVillage() {
        super("Native Village", 2, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        p.incrementAction(2);

        String choix = p.chooseStringFromButtons(
                "Placez la carte du haut sur le plateau ou prenez toutes les cartes en main ?",
                List.of(new Button("Placer", "add"), new Button("Prendre", "take")),
                false
        );

        if (choix.equals("add")) {
            Card c = p.getCardFromDeck();
            if (c != null) {
                p.moveToNativeVillageMat(c);
            }
        } else {
            for (Card c : p.getCardsOnNativeVillageMat()) {
                p.moveToHand(c);
            }
        }
    }
}
