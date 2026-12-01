package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Sorcière marine (Sea Witch)
 * <p>
 * +2 Cartes
 * Tous vos adversaires reçoivent une Malédiction (Curse).
 * Au début de votre prochain tour, +2 Cartes, puis défaussez 2 cartes.
 */
public class SeaWitch extends Card {
    public SeaWitch() {
        super("Sea Witch", 5, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }
    @Override
    public void play(Player p) {
        super.play(p);
        for (int i = 0; i < 2; i++) {
            p.drawToHand();
        }
        p.applyAttackToOtherPlayers(this);
        setDurationActive(true);
    }

    @Override
    public void applyAttack(Player attacker, Player target) {
        // donner une curse à l'adversaire
        Card curse = target.getCardFromSupply("Curse");
        if (curse != null) {
            target.gainTo(curse, target.getDiscard());
        }
    }

    @Override
    public void playDuration(Player p) {
        for (int i = 0; i < 2; i++) {
            p.drawToHand();
        }
        for (int i = 0; i < 2; i++) {
            Card c = p.chooseCardFromHand("Défaussez une carte", false);
            if (c != null) {
                p.moveToDiscard(c);
            }
        }

        setDurationActive(false);
    }
}
