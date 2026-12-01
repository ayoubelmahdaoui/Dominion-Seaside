package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Sauveteur (Salvager)
 * <p>
 * +1 Achat
 * Écartez une carte de votre main. +1 Pièce par Pièce de son coût.
 */
public class Salvager extends Card {
    public Salvager() {
        super("Salvager", 4, CardType.ACTION);
    }
    @Override
    public void play(Player p) {
        super.play(p);
        p.incrementNbBuys(1);
        Card choix = p.chooseCardFromHand("Choisissez une carte à écarter", false);
        if (choix != null) {
            int cost = choix.getCost();
            p.getGame().moveCardToTrash(choix);
            p.incrementMoney(cost);
        }
    }
}
