package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Game;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;
import java.util.List;

/**
 * Carte Ambassadeur (Ambassador)
 * <p>
 * Dévoilez une carte de votre main.
 * Replacez, de votre main, à la réserve, jusqu'à 2 exemplaires de cette carte.
 * Ensuite, tous vos adversaires reçoivent un exemplaire de cette carte.
 */
public class Ambassador extends Card {
    private String revealedCardName;

    public Ambassador() {
        super("Ambassador", 3, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        super.play(p);

        Card revealed = p.chooseCardFromHand("Dévoilez une carte", false);
        if (revealed == null) return;
        revealedCardName = revealed.getName();

        int returned = 0;
        while (returned < 2) {
            Card choix = p.chooseCardFromHand("Replacez un exemplaire à la réserve", c -> c.getName().equals(revealed.getName()), true);
            if (choix == null) break;
            p.moveCardToSupply(choix);
            returned++;
        }

        p.applyAttackToOtherPlayers(this);
    }

    @Override
    public void applyAttack(Player attacker, Player defender) {
        Card gain = attacker.getCardFromSupply(revealedCardName);
        if (gain != null) {
            defender.moveToDiscard(gain);
        }
    }
}
