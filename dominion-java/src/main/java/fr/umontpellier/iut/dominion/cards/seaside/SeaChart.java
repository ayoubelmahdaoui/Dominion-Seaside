package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte marine (Sea Chart)
 * <p>
 * +1 Carte
 * +1 Action
 * Dévoilez la carte du haut de votre pioche. Si vous en avez un exemplaire
 * en jeu, prenez-la en main.
 */
public class SeaChart extends Card {
    public SeaChart() {
        super("Sea Chart", 3, CardType.ACTION);
    }
    @Override
    public void play(Player p) {
        super.play(p);
        p.drawToHand();
        p.incrementAction(1);
        Card top = p.getCardFromDeck();
        if (top == null) return;
        boolean present = p.getCardsInPlay().stream().anyMatch(c -> c.hasName(top.getName()));
        if (present) {
            p.moveToHand(top);
        }
    }
}
