package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.Button;
import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;
import java.util.List;

public class PirateShip extends Card {

    public PirateShip() {
        super("Pirate Ship", 4, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        super.play(p);

        String choix = p.choose(
                "Pirate Ship",
                new ArrayList<>(),
                List.of(
                        new Button("coins", "coins"),
                        new Button("attack", "attack")
                ),
                false
        );

        if (choix.equals("BUTTON:coins")) {
            p.incrementMoney(p.getPirateShipTokens());
            return;
        }
        boolean treasureTrashed = false;

        for (Player other : p.getGame().getPlayers()) {
            if (other != p && !other.isAttackBlocked()) {
                if (attackOnePlayer(p, other)) {
                    treasureTrashed = true;
                }
            }
        }
        if (treasureTrashed) {
            p.addPirateShipToken();
        }
    }

    /**
     * Attaque un seul joueur
     * @return true si un trésor a été écarté
     */
    private boolean attackOnePlayer(Player attacker, Player target) {

        List<Card> revealed = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            Card c = target.drawTopCard();
            if (c != null) {
                revealed.add(c);
            }
        }
        List<Card> treasures = revealed.stream()
                .filter(c -> c.hasType(CardType.TREASURE))
                .toList();

        Card trashed = null;

        if (!treasures.isEmpty()) {
            trashed = attacker.chooseCardFromButtons(
                    "Choisir un trésor à écarter",
                    treasures,
                    false
            );
            if (trashed == null) {
                trashed = treasures.get(0);
            }

            attacker.getGame().moveCardToTrash(trashed);
        }
        for (Card c : revealed) {
            if (c != trashed) {
                target.moveToDiscard(c);
            }
        }
        return trashed != null;
    }
}