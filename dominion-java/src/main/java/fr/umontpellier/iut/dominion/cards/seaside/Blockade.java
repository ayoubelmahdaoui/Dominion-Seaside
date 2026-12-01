package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Game;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;
import fr.umontpellier.iut.dominion.cards.common.Curse;

import java.util.ArrayList;

/**
 * Carte Blocus (Blockade)
 * <p>
 * Recevez une carte coûtant jusqu'à 4 Pièces, en la mettant de côté.
 * Au début de votre prochain tour, prenez-la en main
 * Tant qu'elle est mise de côté, quand un autre joueur en reçoit un
 * exemplaire durant leur tour, il reçoit une Malédiction (Curse).
 */
public class Blockade extends Card {
    private Card card;

    public Blockade() {
        super("Blockade", 4, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        super.play(p);
        card = p.chooseCardFromSupply("Choisie une carte coutant jusqu'à 4 pièces", c -> c.getCost() <= 4, false);
        if (card != null) {
            p.moveToSetAside(card);
            setDurationActive(true);
        }
    }

    @Override
    public void applyAttack(Player attaquant, Player defenseurs) {
        Card curse = defenseurs.getGame().getCardFromSupply("Curse");
        if (curse != null) {
            curse.moveTo(defenseurs.getDiscard());
        }
    }

    public Card getCard() {
        return this.card;
    }

    @Override
    public void playDuration(Player p) {
        if (card != null) {
            p.moveToHand(card);
            card = null;
        }
        setDurationActive(false);
    }
}

