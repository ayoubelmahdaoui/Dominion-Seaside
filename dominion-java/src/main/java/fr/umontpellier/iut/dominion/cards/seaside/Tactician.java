package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Tacticien (Tactician)
 * <p>
 * Si vous avez au moins une carte en main, défaussez votre main, et au debut
 * de votre prochain tour, +5 Cartes, +1 Action, et +1 Achat.
 */
public class Tactician extends Card {
    public Tactician() {
        super("Tactician", 5, CardType.ACTION, CardType.DURATION);
    }
    @Override
    public void play(Player p) {
        super.play(p);
        if (p.getCardsInHand().isEmpty()) {
            return;
        }
        for (Card c : p.getCardsInHand()) {
            p.moveToDiscard(c);
        }
        setDurationActive(true);
    }

    @Override
    public void playDuration(Player p) {
        for (int i = 0; i < 5; i++) {
            p.drawToHand();
        }
        p.incrementAction(1);
        p.incrementNbBuys(1);
        setDurationActive(false);
    }
}
