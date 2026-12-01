package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Havre (Haven)
 * <p>
 * +1 Carte
 * +1 Action
 * Mettez de côté une carte de votre main face cachée (sous cette carte).
 * Au début de votre prochain tour, prenez-la en main.
 */
public class Haven extends Card {
    private Card cardSetAside;

    public Haven() {
        super("Haven", 2, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        p.drawToHand();
        p.incrementAction(1);
        cardSetAside = p.chooseCardFromHand("Mettez une carte de côté", false);
        if (cardSetAside != null) {
            p.moveToCardsSetAside(cardSetAside);
        }
        setDurationActive(true);
    }

    @Override
    public void playDuration(Player p) {
        if (cardSetAside != null) {
            p.moveToHand(cardSetAside);
            cardSetAside = null;
        }
        setDurationActive(false);
    }
}
