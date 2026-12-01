package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Embargo
 * <p>
 * +2 Pièces
 * Écartez ceci pour placer un jeton Embargo sur une pile de la réserve.
 * (Pendant le reste de la partie, quand un joueur achète une carte de cette
 * pile, il reçoit une Malédiction (Curse).)
 */
public class Embargo extends Card {
    public Embargo() {
        super("Embargo", 2, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        p.incrementMoney(2);
        Card chosen = p.chooseCardFromSupply("Choisissez une pile pour placer un jeton Embargo", c -> true, false);
        if (chosen != null) {
            p.addEmbargoTokenToSupply(chosen.getName());
            p.getGame().moveCardToTrash(this);
        }
    }
}
