package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Quai (Wharf)
 * <p>
 * Maintenant et au début de votre prochain tour : +2 Cartes et +1 Achat.
 */
public class Wharf extends Card {
    public Wharf() {
        super("Wharf", 5, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        p.drawToHand();
        p.drawToHand();
        p.incrementNbBuys(1);
        setDurationActive(true);
    }

    @Override
    public void playDuration(Player p) {
        p.drawToHand();
        p.drawToHand();
        p.incrementNbBuys(1);
        setDurationActive(false);
    }
}
