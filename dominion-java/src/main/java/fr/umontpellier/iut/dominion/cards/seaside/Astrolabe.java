package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Game;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;

/**
 * Carte Astrolabe
 * <p>
 * Maintenant et au début de votre prochain tour :
 * +1 Pièce
 * +1 Achat
 */
public class Astrolabe extends Card {
    public Astrolabe() {
        super("Astrolabe", 3, CardType.TREASURE, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        p.incrementMoney(1);
        p.incrementNbBuys(1);
        setDurationActive(true);
    }

    @Override
    public void playDuration(Player p) {
        p.incrementMoney(1);
        p.incrementNbBuys(1);
        setDurationActive(false);
    }
}
