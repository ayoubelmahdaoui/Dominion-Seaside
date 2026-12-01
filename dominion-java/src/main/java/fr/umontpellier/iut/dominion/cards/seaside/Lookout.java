package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;
import java.util.List;

/**
 * Carte Vigie (Lookout)
 * <p>
 * +1 Action
 * Consultez les 3 premières cartes des votre pioche. Écartez-en une.
 * Défaussez-en une. Placez la carte restante sur le haut de votre pioche.
 */
public class Lookout extends Card {
    public Lookout() {
        super("Lookout", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementAction(1);
        List<Card> threeFirst = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Card c = p.getCardFromDeck();
            if (c != null) {
                c.moveTo(threeFirst);
            }
        }

        Card toTrash = p.chooseCardFromButtons("Choisi une carte à écarté", threeFirst, false);
        if (toTrash != null) {
            threeFirst.remove(toTrash);
            p.getGame().moveCardToTrash(toTrash);
        }

        Card toDiscard = p.chooseCardFromButtons("Choisi une carte à défausser", threeFirst, false);
        if (toDiscard != null) {
            threeFirst.remove(toDiscard);
            p.moveToDiscard(toDiscard);
        }

        if (!threeFirst.isEmpty()) {
            p.moveToDraw(threeFirst.getFirst());
        }
    }
}
