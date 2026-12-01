package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;

/**
 * Carte Corsaire (Corsair)
 * <p>
 * +2 Pièces
 * Au début de votre prochain tour, +1 Carte. D'ici là, chacun de vos
 * adversaires écarte le premier Argent ou Or qu'il joue à chaque tour.
 */
public class Corsair extends Card {
    public Corsair() {
        super("Corsair", 5, CardType.ACTION, CardType.DURATION, CardType.ATTACK);}
    @Override
    public void play(Player p) {
        p.incrementMoney(2);
        setDurationActive(true);
        p.applyAttackToOtherPlayers(this);
    }

    @Override
    public void applyAttack(Player attacker, Player victim) {
        victim.addCorsairEffect(attacker);
    }
    @Override
    public void playDuration(Player p) {
        p.drawToHand();

        // enlever effet chez tous les joueurs
        for (Player other : p.getGame().getPlayers()) {
            other.removeCorsairEffect(p);
        }

        setDurationActive(false);
    }

}
