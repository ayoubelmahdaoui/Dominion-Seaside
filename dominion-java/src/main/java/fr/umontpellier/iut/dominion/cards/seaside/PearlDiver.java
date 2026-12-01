package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.Button;
import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;
import java.util.List;

/**
 * Carte Plongeur de perles (Pearl Diver)
 * <p>
 * +1 Carte
 * +1 Action
 * Consultez la carte du bas de votre pioche. Vous pouvez la placer sur le haut.
 */
public class PearlDiver extends Card {
    public PearlDiver() {
        super("Pearl Diver", 2, CardType.ACTION);
    }
    @Override
    public void play(Player p) {
        super.play(p);

        p.drawToHand();
        p.incrementAction(1);

        List<Card> draw = p.getDraw();

        if (draw.isEmpty()) return;

        Card bottom = draw.getFirst();
        String choix = p.choose(
                "Mettre la carte du bas au dessus ?",
                new ArrayList<>(),
                List.of(
                        new Button("y", "y"),
                        new Button("n", "n")
                ),
                false
        );
        if (choix.equals("BUTTON:y")) {
            draw.removeFirst();
            draw.addLast(bottom);
        }
    }
}
