package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;
import java.util.List;
import fr.umontpellier.iut.dominion.Button;

/**
 * Carte Navigateur (Navigator)
 * <p>
 * +2 Pièces
 * Consultez les 5 premières cartes de votre pioche.
 * Défaussez-les toutes ou replacez-les sur votre pioche dans l'ordre de
 * votre choix.
 */
public class Navigator extends Card {
    public Navigator() {
        super("Navigator", 4, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        p.incrementMoney(2);

        List<Card> revealed = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Card c = p.getCardFromDeck();
            if (c != null) {
                c.moveTo(revealed);
            }
        }

        String choix = p.chooseStringFromButtons(
                "Défaussez toutes les cartes ou replacez-les sur la pioche ?",
                List.of(new Button("Défausser tout", "y"), new Button("Replacer", "n")),
                false);

        if (choix.equals("y")) {
            for (Card c : new ArrayList<>(revealed)) {
                p.moveToDiscard(c);
            }
        } else {
            while (!revealed.isEmpty()) {
                Card c = p.chooseCardFromButtons("Replacez une carte sur la pioche", revealed, false);
                if (c != null) {
                    revealed.remove(c);
                    p.moveToDraw(c);
                }
            }
        }
    }
}
