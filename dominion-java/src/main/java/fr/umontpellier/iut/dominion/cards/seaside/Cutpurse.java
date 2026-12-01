package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Game;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Coupeur de bourse (Cutpurse)
 * <p>
 * +2 Pièces
 * Tous vos adversaires défaussent un Cuivre (Copper) (ou dévoilent une main
 * sans Cuivre).
 */
public class Cutpurse extends Card {
    public Cutpurse() {
        super("Cutpurse", 4, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        p.incrementMoney(2);
        p.applyAttackToOtherPlayers(this);
    }

    @Override
    public void applyAttack(Player attacker, Player defenseur) {
        Card copper = null;
        for (Card c : defenseur.getCardsInHand()) {
            if (c.getName().equals("Copper")) {
                copper = c;
                break;
            }
        }

        if (copper != null) {
            defenseur.moveToDiscard(copper);
            attacker.getGame().log(defenseur.toLog() + " défausse un " + copper.toLog());
        } else {
            attacker.getGame().log(defenseur.toLog() + " dévoile sa main sans Cuivre : " + defenseur.getCardsInHand());
        }
    }
}
