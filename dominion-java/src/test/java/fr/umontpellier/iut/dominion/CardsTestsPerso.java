package fr.umontpellier.iut.dominion;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import fr.umontpellier.iut.dominion.cards.Card;

import static org.junit.jupiter.api.Assertions.*;

public class CardsTestsPerso extends BaseTestClass {


    /*
     ** Tests sur Corsair
     *
     * Test si le 1er Silver va dans Trash
     */
    @Test
    void test_corsair_trashes_first_silver() {
        setup2pGame("Corsair");
        Card c = getCardFromSupply("Corsair");
        Card[] silvers = getCardsFromSupply("Silver", 2);

        c.moveTo(p1.hand);
        discardHand(p2);
        silvers[0].moveTo(p2.hand);
        silvers[1].moveTo(p2.hand);

        playTurn("HAND:Corsair", "");
        endTurn();

        playTurn("HAND:Silver", "HAND:Silver", "");
        assertCardInLocation(silvers[0], trashedCards);
        assertCardInLocation(silvers[1], p2.inPlay);
        endTurn();
    }

    /*
    ** Test si il ne trash pas Copper mais le Gold
     */

    @Test
    void test_corsair_trashes_gold_only() {
        setup2pGame("Corsair");
        Card c = getCardFromSupply("Corsair");
        Card gold = getCardFromSupply("Gold");
        Card copper = getCardFromSupply("Copper");

        c.moveTo(p1.hand);
        discardHand(p2);
        copper.moveTo(p2.hand);
        gold.moveTo(p2.hand);

        playTurn("HAND:Corsair", "");
        endTurn();

        playTurn("HAND:Copper", "HAND:Gold", "");
        assertCardInLocation(copper, p2.inPlay);
        assertCardInLocation(gold, trashedCards);
        endTurn();
    }

    /*
    ** Tests sur TildPool
    *
    * Test l'effet immédiat
     */
    @Test
    void test_tide_pools_draws_and_gives_action() {
        setup2pGame("Tide Pools");
        Card c = getCardFromSupply("Tide Pools");
        Card[] duchies = getCardsFromSupply("Duchy", 3);

        c.moveTo(p1.hand);
        duchies[0].moveTo(p1.draw);
        duchies[1].moveTo(p1.draw);
        duchies[2].moveTo(p1.draw);

        playTurn("HAND:Tide Pools", "");
        assertPlayerState(p1, 0, 1, 1);
        assertCardInLocation(duchies[0], p1.hand);
        assertCardInLocation(duchies[1], p1.hand);
        assertCardInLocation(duchies[2], p1.hand);
        endTurn();
    }

    /*
    ** Test l'effet duration
     */

    @Test
    void test_tide_pools_discard_next_turn() {
        setup2pGame("Tide Pools");
        Card c = getCardFromSupply("Tide Pools");
        Card[] silvers = getCardsFromSupply("Silver", 2);

        c.moveTo(p1.hand);
        playTurn("HAND:Tide Pools", "");
        endTurn();

        playTurn("");
        endTurn();

        silvers[0].moveTo(p1.hand);
        silvers[1].moveTo(p1.hand);

        playTurn("HAND:Silver", "HAND:Silver", "");
        assertCardInLocation(silvers[0], p1.discard);
        assertCardInLocation(silvers[1], p1.discard);
        endTurn();
    }

    /*
     ** Test possibilité d'achat sans recevoir de malédiction sur lui meme
     */

    @Test
    void test_blockade_self_immunity() {
        setup2pGame("Blockade", "Silver");
        Card blockade = getCardFromSupply("Blockade");
        Card silverSupply = getCardFromSupply("Silver");
        blockade.moveTo(p1.hand);

        playTurn("HAND:Blockade", "SUPPLY:Silver", "");
        assertCardInLocation(silverSupply, p1.cardsSetAside);
        endTurn();

        playTurn("");
        endTurn();

        playTurn("HAND:Copper", "HAND:Copper", "HAND:Copper", "SUPPLY:Silver");

        boolean silverInHand = false;
        for (Card c : p1.hand) {
            if (c.getName().equals("Silver")) silverInHand = true;
        }
        assertTrue(silverInHand);

        for (Card c : p1.discard) {
            assertFalse(c.getName().equals("Curse"), "L'attaquant ne doit pas se donner de Curse");
        }
    }


    /*
     ** Test si Corsaire écarte uniquement les cartes jouer depuis la main et pas les effets qui s'active au début du tour
     */
    @Test
    void test_corsair_vs_astrolabe() {
        setup2pGame("Corsair", "Astrolabe", "Silver");
        Card corsair = getCardFromSupply("Corsair");
        Card astrolabe = getCardFromSupply("Astrolabe");
        Card silver = getCardFromSupply("Silver");

        corsair.moveTo(p1.hand);
        playTurn("HAND:Corsair", "");
        endTurn();

        astrolabe.moveTo(p2.inPlay);
        astrolabe.setDurationActive(true);
        silver.moveTo(p2.hand);

        playTurn("HAND:Silver", "");

        assertCardInLocation(astrolabe, p2.inPlay);
        assertCardInLocation(silver, trashedCards);
    }

    @Test
    void test_bazaar_caravan_combo() {
        setup2pGame("Bazaar", "Caravan");

        Card bazaar = getCardFromSupply("Bazaar");
        Card caravan = getCardFromSupply("Caravan");

        bazaar.moveTo(p1.hand);
        caravan.moveTo(p1.hand);

        playTurn("HAND:Bazaar", "HAND:Caravan", "");

        assertEquals(1, p1.getMoney());
        assertEquals(1, p1.getNumberOfBuys());
        assertTrue(p1.hand.size() >= 5);
    }

    @Test
    void test_fishing_village_wharf_combo() {
        setup2pGame("Fishing Village", "Wharf");

        Card fv = getCardFromSupply("Fishing Village");
        Card wharf = getCardFromSupply("Wharf");

        fv.moveTo(p1.hand);
        wharf.moveTo(p1.hand);

        playTurn("HAND:Fishing Village", "HAND:Wharf", "");

        assertEquals(1, p1.getMoney());
        assertEquals(2, p1.getNumberOfBuys());
        assertTrue(p1.hand.size() >= 5);
    }



    @Test
    void test_merchant_ship_bazaar_combo() {
        setup2pGame("Merchant Ship", "Bazaar");

        Card ms = getCardFromSupply("Merchant Ship");
        Card bazaar = getCardFromSupply("Bazaar");

        bazaar.moveTo(p1.hand);
        ms.moveTo(p1.hand);

        playTurn("HAND:Bazaar", "HAND:Merchant Ship", "");

        assertEquals(3, p1.getMoney());
        assertTrue(p1.getNumberOfActions() >= 1);
    }

    @Test
    void test_outpost_extra_turn() {
        setup2pGame("Outpost");
        Card outpost = getCardFromSupply("Outpost");

        outpost.moveTo(p1.hand);

        playTurn("HAND:Outpost", "");
        endTurn();

        assertEquals(p1.player, game.getCurrentTurnPlayer());
    }

    @Test
    void test_outpost_draw_reduced() {
        setup2pGame("Outpost");
        Card outpost = getCardFromSupply("Outpost");

        outpost.moveTo(p1.hand);

        playTurn("HAND:Outpost", "");
        endTurn();

        assertEquals(3, p1.hand.size());
    }

    @Test
    void test_navigator_discard_all() {
        setup2pGame("Navigator");
        Card nav = getCardFromSupply("Navigator");
        Card[] cards = getCardsFromSupply("Copper", 5);

        for (Card c : cards) c.moveTo(p1.draw);

        nav.moveTo(p1.hand);

        playTurn("HAND:Navigator", "BUTTON:y", "");

        for (Card c : cards) {
            assertCardInLocation(c, p1.discard);
        }
    }

    @Test
    void test_monkey_draw_next_turn() {
        setup2pGame("Monkey");
        Card monkey = getCardFromSupply("Monkey");
        Card estate = getCardFromSupply("Estate");

        monkey.moveTo(p1.hand);
        estate.moveTo(p1.draw);

        playTurn("HAND:Monkey", "");
        endTurn();

        playTurn("");
        endTurn();

        playTurn("");

        assertCardInLocation(estate, p1.hand);
        assertCardInLocation(monkey, p1.inPlay);
    }

    /*
     ** Test la protection de Lighthouse contre l'attaque de Cutpurse
     */
    @Test
    void test_cutpurse_vs_lighthouse() {
        setup2pGame("Cutpurse", "Lighthouse");
        Card cutpurse = getCardFromSupply("Cutpurse");
        Card lighthouse = getCardFromSupply("Lighthouse");

        p2.hand.clear();
        p2.discard.clear();

        lighthouse.moveTo(p2.hand);
        playTurn("");
        endTurn();

        playTurn("HAND:Lighthouse", "");
        endTurn();

        cutpurse.moveTo(p1.hand);
        Card myCopper = getCardFromSupply("Copper");
        myCopper.moveTo(p2.hand);

        boolean lighthouseInPlay = false;
        for (int i = 0; i < p2.inPlay.size(); i++) {
            if (p2.inPlay.get(i).getName().equals("Lighthouse")) {
                lighthouseInPlay = true;
            }
        }
        assertTrue(lighthouseInPlay, "Le Phare doit rester dans p2.inPlay après endTurn");

        playTurn("HAND:Cutpurse", "");

        assertCardInLocation(myCopper, p2.hand);

        for (int i = 0; i < p2.discard.size(); i++) {
            Card c = p2.discard.get(i);
            assertFalse(c.getName().equals("Copper"), "L'attaque a traversé le Phare");
        }
    }

    @Test
    void test_island_victory_points() {
        setup2pGame("Island");
        Card island = getCardFromSupply("Island");
        Card province = getCardFromSupply("Province");

        island.moveTo(p1.hand);
        province.moveTo(p1.hand);

        // Place Island + Province sur Island Mat
        playTurn("HAND:Island", "HAND:Province", "");
        assertCardInLocation(island, p1.islandMat);
        assertCardInLocation(province, p1.islandMat);
        endTurn();
    }


    @Test
    void test_fishing_village() {
        setup2pGame("Fishing Village");
        Card fv = getCardFromSupply("Fishing Village");

        fv.moveTo(p1.hand);

        playTurn("HAND:Fishing Village", "");

        assertEquals(2, p1.getNumberOfActions());
        assertEquals(1, p1.getMoney());
        endTurn();

        playTurn("");
        endTurn();

        playTurn("");

        assertEquals(2, p1.getNumberOfActions(), "Le bonus d'action du 2ème tour doit être appliqué");

        assertEquals(1, p1.getMoney(), "Le bonus de monnaie du 2ème tour doit être de 1");

        assertFalse(fv.isDurationActive(), "La durée ne doit plus être active après son déclenchement");
    }

    @Test
    void test_caravan_draw_timing() {
        setup2pGame("Caravan");
        Card caravan = getCardFromSupply("Caravan");

        caravan.moveTo(p1.hand);
        assertEquals(6, p1.hand.size());

        playTurn("HAND:Caravan", "");
        assertEquals(6, p1.hand.size(), "Après avoir joué Caravane, on a remplacé la carte posée par une nouvelle");

        endTurn();
        playTurn("");
        endTurn();
        playTurn("");

        assertEquals(6, p1.hand.size(), "P1 devrait avoir 6 cartes (5 de base + 1 de la Caravane)");
    }

    @Test
    void test_salvager_trashing_island() {
        setup2pGame("Salvager", "Island");
        Card salvager = getCardFromSupply("Salvager");
        Card island = getCardFromSupply("Island");

        salvager.moveTo(p1.hand);
        island.moveTo(p1.hand);

        playTurn("HAND:Salvager", "HAND:Island", "");

        assertCardInLocation(island, trashedCards);
        assertEquals(4, p1.getMoney(), "Le Salvager devrait donner 4 pièces en écartant une Île");
        assertEquals(2, p1.getNumberOfBuys());
    }


    @Test
    void test_lookout_trash_discard_replace() {
        setup2pGame("Lookout");
        Card lookout = getCardFromSupply("Lookout");
        Card silver = getCardFromSupply("Silver");
        Card copper = getCardFromSupply("Copper");
        Card estate = getCardFromSupply("Estate");

        lookout.moveTo(p1.hand);
        estate.moveTo(p1.draw);
        copper.moveTo(p1.draw);
        silver.moveTo(p1.draw);

        playTurn("HAND:Lookout", "BUTTON:Silver", "BUTTON:Copper", "");
        assertPlayerState(p1, 0, 1, 1);
        assertCardInLocation(silver, trashedCards);
        assertCardInLocation(copper, p1.discard);
        assertEquals("Estate", p1.draw.getLast().getName());
        endTurn();

        assertCardInLocation(lookout, p1.discard);
    }


    @Test
    void test_pearl_diver_sea_chart_combo() {
        setup2pGame("Pearl Diver", "Sea Chart");
        Card diver = getCardFromSupply("Pearl Diver");
        Card chart = getCardFromSupply("Sea Chart");
        Card silver = getCardFromSupply("Silver");

        p1.draw.clear();
        p1.draw.add(silver);
        p1.draw.add(getCardFromSupply("Copper"));
        p1.draw.add(getCardFromSupply("Copper"));

        getCardFromSupply("Silver").moveTo(p1.inPlay);

        diver.moveTo(p1.hand);
        chart.moveTo(p1.hand);

        playTurn("HAND:Pearl Diver", "BUTTON:y", "");
        playTurn("HAND:Sea Chart", "");

        boolean silverInHand = false;
        for (Card c : p1.hand) {
            if (c.getName().equals("Silver")) silverInHand = true;
        }
        assertTrue(silverInHand, "Sea Chart aurait dû prendre le Silver en main car il y en a un en jeu");
    }



    @Test
    void test_sea_hag_attack() {
        setup2pGame("Sea Hag", "Curse");
        Card seaHag = getCardFromSupply("Sea Hag");
        Card topCardP2 = p2.draw.get(p2.draw.size() - 1);

        seaHag.moveTo(p1.hand);
        playTurn("HAND:Sea Hag", "");

        //L'ancienne carte du haut de P2 doit être en défausse
        assertCardInLocation(topCardP2, p2.discard);

        // Une Malédiction doit être sur le dessus du deck de P2
        Card curse = p2.draw.get(p2.draw.size() - 1);
        assertEquals("Curse", curse.getName(), "Une Malédiction devrait être sur le deck de P2");
    }

    @Test
    void test_native_village_salvager_combo() {
        setup2pGame("Native Village", "Salvager", "Province");     
           

        Card nv = getCardFromSupply("Native Village");
        Card salvager = getCardFromSupply("Salvager");
        Card province = getCardFromSupply("Province");

        // Préparation : On met une Province sur le deck
        p1.draw.clear();
        p1.draw.add(province);

        // Action : On joue Native Village pour stocker la Province
        nv.moveTo(p1.hand);
        playTurn("HAND:Native Village", "BUTTON:add", "");

        // Vérification : La province est bien sur le plateau Native Village
        assertTrue(p1.nativeVillageMat.contains(province));

        // Plus tard : On joue un autre Native Village pour tout reprendre en main
        nv.moveTo(p1.hand);
        playTurn("HAND:Native Village", "BUTTON:take", "");
        assertTrue(p1.hand.contains(province));

        // On utilise le Salvager pour écarter cette Province (coût 8)
        salvager.moveTo(p1.hand);
        playTurn("HAND:Salvager", "HAND:Province", "");

        // Vérification : On doit avoir 8 pièces (coût de la Province)
        assertEquals(8, p1.getMoney(), "Le Salvager aurait dû donner 8 pièces en écartant la Province récupérée");
        assertTrue(trashedCards.contains(province));
    }

    @Test
    void test_outpost_extra_turn_with_three_cards() {
        setup2pGame("Outpost");
        Card outpost = getCardFromSupply("Outpost");
        outpost.moveTo(p1.hand);

        playTurn("HAND:Outpost", "");
        assertCardInLocation(outpost, p1.inPlay);
        endTurn();

        assertEquals(p1.player, game.getCurrentTurnPlayer(), "P1 devrait rejouer un tour immédiatement");
        assertEquals(3, p1.hand.size(), "P1 ne devrait avoir pioché que 3 cartes pour son tour Outpost");

        playTurn("");
        endTurn();
    }

    @Test
    void test_haven_empty_hand() {
        setup2pGame("Haven");
        Card haven = getCardFromSupply("Haven");

        discardHand(p1);
        haven.moveTo(p1.hand);

        Card drawnCard = p1.draw.getLast();
        playTurn("HAND:Haven", "HAND:" + drawnCard.getName(), "");

        assertPlayerState(p1, 0, 1, 1);
        assertCardInLocation(drawnCard, p1.cardsSetAside);
        assertTrue(p1.hand.isEmpty());
        endTurn();
        assertCardInLocation(haven, p1.inPlay);
    }
}
