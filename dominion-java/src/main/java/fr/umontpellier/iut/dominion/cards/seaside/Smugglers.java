package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.List;

/**
 * Contrebandiers (Smugglers)
 * <p>
 * Recevez un exemplaire d'une carte coûtant jusqu'à 6 Pièces que le joueur
 * à votre droite a reçues à son dernier tour.
 */
public class Smugglers extends Card {
    public Smugglers() {
        super("Smugglers", 3, CardType.ACTION);
    }
    @Override
    public void play(Player p) {
        super.play(p);

        Player right = p.getGame().getRightPlayer(p);

        List<Card> gained = right.getGainedLastTurn();

        Card choix = p.chooseCardFromSupply(
                "Choisir une carte gagnée",
                c -> gained.stream()
                        .anyMatch(g -> g.getName().equals(c.getName()))
                        && c.getCost() <= 6,
                true
        );

        if (choix != null) {
            p.gainTo(choix, p.getDiscard());
        }
    }
}
