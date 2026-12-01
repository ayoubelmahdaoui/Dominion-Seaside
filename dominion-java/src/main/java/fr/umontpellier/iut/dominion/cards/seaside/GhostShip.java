package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Vaisseau fantôme (Ghost Ship)
 * <p>
 * +2 Cartes
 * Tous vos adversaires ayant au moins 4 cartes en main placent des cartes
 * de leur main sur leur pioche jusqu'à avoir 3 cartes en main.
 */
public class GhostShip extends Card {
    public GhostShip() {
        super("Ghost Ship", 5, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        p.drawToHand();
        p.drawToHand();
        p.applyAttackToOtherPlayers(this);
    }

    @Override
    public void applyAttack(Player attacker, Player defender) {
        while (defender.getCardsInHand().size() > 3) {
            Card c = defender.chooseCardFromHand("Remettez une carte sur votre pioche", false);
            if (c != null) {
                defender.moveToDraw(c);
            }
        }
    }
}
