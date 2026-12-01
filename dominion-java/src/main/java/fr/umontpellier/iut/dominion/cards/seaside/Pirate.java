package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Pirate
 * <p>
 * Au début de votre prochain tour, recevez en main un Trésor coûtant jusqu'à
 * 6 Pièces.
 * Quand un joueur reçoit un Trésor, vous pouvez jouer cette carte depuis votre
 * main.
 */
public class Pirate extends Card {
    public Pirate() {
        super("Pirate", 5, CardType.ACTION, CardType.DURATION, CardType.REACTION);
    }
    @Override
    public void play(Player p) {
        super.play(p);
        setDurationActive(true);

    }

    @Override
    public void playDuration(Player p) {

        Card gain = p.chooseCardFromSupply(
                "Choisissez un Trésor coûtant jusqu'à 6",
                c -> c.hasType(CardType.TREASURE) && c.getCost() <= 6,
                true
        );

        if (gain != null) {
            p.moveToHand(gain);
        }

        setDurationActive(false);
    }
}
