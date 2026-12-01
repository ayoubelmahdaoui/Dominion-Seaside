package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;
import java.util.List;

import fr.umontpellier.iut.dominion.Button;

/**
 * Carte Explorateur (Explorer)
 * <p>
 * Vous pouvez dévoiler une Province de votre main. Si vous le faites, recevez
 * un Or (Gold) en main. Sinon, recevez un Argent (Silver) en main.
 */
public class Explorer extends Card {
    public Explorer() {
        super("Explorer", 5, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        Card province = p.chooseCardFromHand(
                "Dévoilez une Province ?",
                c -> c.getName().equals("Province"),
                true
        );

        if (province != null) {
            Card gold = p.getCardFromSupply("Gold");
            if (gold != null) {
                p.moveToHand(gold);
            }
        } else {
            Card silver = p.getCardFromSupply("Silver");
            if (silver != null) {
                p.moveToHand(silver);
            }
        }
    }


}
