    package fr.umontpellier.iut.dominion;
    
    import java.util.ArrayList;
    import java.util.Collections;
    import java.util.List;
    import java.util.StringJoiner;
    import java.util.function.Predicate;
    import java.util.stream.Collectors;
    
    import fr.umontpellier.iut.dominion.cards.Card;
    import fr.umontpellier.iut.dominion.cards.seaside.Blockade;
    import fr.umontpellier.iut.dominion.cards.seaside.Treasury;
    import fr.umontpellier.iut.dominion.gui.Utils;
    
    /**
     * Un joueur de Dominion
     */
    public class Player {
        /**
         * Nom du joueur
         */
        private final String name;

        private final List<Player> corsairAttackers = new ArrayList<>();
        private boolean corsairTriggeredThisTurn = false;

        private boolean drawReducedNextTurn = false;

        private boolean extraTurnPending = false;
        private boolean isExtraTurn = false;
        /**
         * Nombre d'actions disponibles
         */
        private int numberOfActions;
        private boolean sailorEffectActive = false;
        private boolean sailorUsedThisTurn = false;
    
        private List<Card> gainedThisTurn = new ArrayList<>();
        private List<Card> gainedLastTurn = new ArrayList<>();
    
        private int pirateShipTokens = 0;
    
        /**
         * Nombre d'achats disponibles
         */
        private int numberOfBuys;
        private boolean gainedVictoryThisTurn;
    
        /**
         * Nombre de pièces disponibles pour acheter des cartes
         */
        private int money;
    
        /**
         * La partie en cours
         */
        private final Game game;

        /**
         * Liste des cartes dans la main du joueur
         */
        private final List<Card> hand;
        /**
         * Liste des cartes dans la défausse du joueur
         */
        private final List<Card> discard;
    
        /**
         * Liste des cartes dans la pioche du joueur (on considère que le dessus de
         * la pioche est à la fin de la liste)
         */
        private final List<Card> draw;
    
        /**
         * Listes des cartes qui ont été jouées pendant le tour courant
         */
        private final List<Card> inPlay;
    
        /**
         * Liste des cartes actuellement mises de côté par une action (par exemple Haven
         * of Blockade) qui ne sont pas considérées comme "in play" ni sur aucun des
         * tapis spéciaux du joueur (island mat, native village mat, etc.)
         */
        private final List<Card> cardsSetAside;
    
        /**
         * Liste des cartes mises de côté sur le plateau île (island mat) du joueur
         */
        private final List<Card> islandMat;
    
        /**
         * Liste des cartes mises de côté sur le plateau correspondant à la carte Native
         * Village du joueur
         */
        private final List<Card> nativeVillageMat;
    
        /**
         * Pour la carte lighthouse permet de bloquer les cartes de type attaque
         */
        /**
         * Constructeur
         * <p>
         * Initialise les différentes piles de cartes du joueur, place 3 cartes
         * Estate et 7 cartes Copper dans la défausse du joueur puis fait piocher 5
         * cartes en main au joueur.
         *
         * @param name: le nom du joueur
         * @param game: le jeu en cours
         */
        public Player(String name, Game game) {
            this.name = name;
            this.game = game;
            // Prépare les listes de cartes
            hand = new ArrayList<>();
            discard = new ArrayList<>();
            draw = new ArrayList<>();
            inPlay = new ArrayList<>();
            cardsSetAside = new ArrayList<>();
            islandMat = new ArrayList<>();
            nativeVillageMat = new ArrayList<>();
            gainedVictoryThisTurn = false;
    
            // Ajoute 3 Estate et 7 Copper (pris dans la réserve du jeu) dans la
            // défausse du joueur
            for (int i = 0; i < 3; i++)
                getCardFromSupply("Estate").moveTo(discard);
            for (int i = 0; i < 7; i++)
                getCardFromSupply("Copper").moveTo(discard);
    
            // Mélange la défausse, construit la pioche et pioche 5 cartes en main
            Collections.shuffle(discard);
            while (!discard.isEmpty()) {
                discard.getLast().moveTo(draw);
            }
            for (int i = 0; i < 5; i++) {
                draw.getLast().moveTo(hand);
            }
        }
    
        /**
         * Getters et setters
         */
        public String getName() {
            return name;
        }
    
        public int getIndex() {
            return game.getPlayerIndex(this);
        }
    
        public int getMoney() {
            return money;
        }
    
        public int getNumberOfActions() {
            return numberOfActions;
        }
    
        public int getNumberOfBuys() {
            return numberOfBuys;
        }
    
        public Game getGame() {
            return game;
        }
    
        /**
         * Renvoie une liste des cartes que le joueur a en main.
         * <p>
         * La liste renvoyée est une copie de la liste {@code hand} du joueur.
         * Elle contient les mêmes cartes mais une modification de la liste renvoyée ne
         * modifie pas la liste originale.
         */
        public List<Card> getCardsInHand() {
            return new ArrayList<>(hand);
        }
    
        /**
         * Renvoie une liste des cartes que le joueur a dans sa défausse.
         * <p>
         * La liste renvoyée est une copie de la liste {@code discard} du joueur.
         * Elle contient les mêmes cartes mais une modification de la liste renvoyée ne
         * modifie pas la liste originale.
         */
        public List<Card> getCardsInDiscard() {
            return new ArrayList<>(discard);
        }
    
        /**
         * Renvoie une liste des cartes que le joueur a dans sa pioche.
         * <p>
         * La liste renvoyée est une copie de la liste {@code draw} du joueur.
         * Elle contient les mêmes cartes mais une modification de la liste renvoyée ne
         * modifie pas la liste originale.
         */
        public List<Card> getCardsInDraw() {
            return new ArrayList<>(draw);
        }
    
        /**
         * Renvoie une liste des cartes que le joueur a en jeu.
         * <p>
         * La liste renvoyée est une copie de la liste {@code inPlay} du joueur.
         * Elle contient les mêmes cartes mais une modification de la liste renvoyée ne
         * modifie pas la liste originale.
         */
        public List<Card> getCardsInPlay() {
            return new ArrayList<>(inPlay);
        }
    
        /**
         * Renvoie une liste des cartes que le joueur a mises de côté.
         * <p>
         * La liste renvoyée est une copie de la liste {@code cardsSetAside} du joueur.
         * Elle contient les mêmes cartes mais une modification de la liste renvoyée ne
         * modifie pas la liste originale.
         */
        public List<Card> getCardsSetAside() {
            return new ArrayList<>(cardsSetAside);
        }
    
        /**
         * Renvoie une liste des cartes que le joueur a sur son plateau île (island
         * mat).
         * <p>
         * La liste renvoyée est une copie de la liste {@code islandMat} du joueur.
         * Elle contient les mêmes cartes mais une modification de la liste renvoyée ne
         * modifie pas la liste originale.
         */
        public List<Card> getCardsOnIslandMat() {
            return new ArrayList<>(islandMat);
        }
    
        /**
         * Renvoie une liste des cartes que le joueur a sur son plateau Native Village.
         * <p>
         * La liste renvoyée est une copie de la liste {@code nativeVillageMat} du
         * joueur.
         * Elle contient les mêmes cartes mais une modification de la liste renvoyée ne
         * modifie pas la liste originale.
         */
        public List<Card> getCardsOnNativeVillageMat() {
            return new ArrayList<>(nativeVillageMat);
        }

        public boolean isAttackBlocked() {
            return getCardsInPlay().stream()
                    .anyMatch(c -> c.hasName("Lighthouse") && c.isDurationActive());
        }

        public int getPirateShipTokens() {
            return pirateShipTokens;
        }
    
        public void addPirateShipToken() {
            pirateShipTokens++;
        }
    
        /**
         * Renvoie une liste de toutes les cartes possédées par le joueur
         */
        public List<Card> getAllOwnedCards() {
            List<Card> allCards = new ArrayList<>();
            allCards.addAll(hand);
            allCards.addAll(discard);
            allCards.addAll(draw);
            allCards.addAll(inPlay);
            allCards.addAll(cardsSetAside);
            allCards.addAll(islandMat);
            allCards.addAll(nativeVillageMat);
            return allCards;
        }

        public void setDrawReducedNextTurn(boolean b) {
            drawReducedNextTurn = b;
        }
    
        /**
         * Renvoie le nombre total de points de victoire du joueur
         * <p>
         * Ce total est calculé en ajoutant les valeurs individuelles de toutes les
         * cartes possédées par le joueur (en utilisant la méthode
         * {@code getVictoryValue()}) des cartes
         */
        public int getVictoryPoints() {
            int pts = 0;
            for (Card carte : getAllOwnedCards()) {
                pts += carte.getVictoryValue();
            }
            return pts;
        }
    
        /**
         * Incrémente le nombre de pièces du joueur ({@code money})
         *
         * @param n nombre de pièces à ajouter (ce nombre peut être négatif si l'on
         *          souhaite diminuer le nombre de pièces)
         */
        public void incrementMoney(int n) {
            money += n;
        }
    
        public void incrementAction(int n) {
            numberOfActions += n;
        }
    
        public void incrementNbBuys(int n) {
            numberOfBuys += n;
        }
    
        /**
         * Déplace une carte dans la main du joueur.
         *
         * @param c la carte à déplacer
         */
        public void moveToHand(Card c) {
            c.moveTo(hand);
        }
    
        public void moveToDiscard(Card c) {
            c.moveTo(discard);
        }
    
        public void moveToSetAside(Card c) {
            c.moveTo(cardsSetAside);
        }
    
        public void moveToDraw(Card c) {
            c.moveTo(draw);
        }
        /**
         * je move ans le supply hachek milkshake
         **/
        public void moveCardToSupply(Card c) {
            for (SupplyPile pile : game.getSupplyPiles()) {
                if (pile.getName().equals(c.getName())) {
                    c.moveTo(pile);
                }
            }
        }
    
        public void moveToCardsSetAside(Card c) {
            c.moveTo(cardsSetAside);
        }


        public void giveExtraTurn() {
            if (!extraTurnPending && !isExtraTurn) {
                extraTurnPending = true;
            }
        }

        public boolean hasExtraTurnPending() {
            return extraTurnPending;
        }

        public void startExtraTurn() {
            extraTurnPending = false;
            isExtraTurn = true;
        }

        public void endExtraTurn() {
            isExtraTurn = false;
        }

        public boolean isExtraTurn() {
            return isExtraTurn;
        }
    
    
        /**
         * Renvoie la carte qui se trouve au sommet de la pioche du joueur.
         * <p>
         * Si la pioche du joueur est vide, on commence par mélanger la défausse
         * et transférer toutes les cartes de la défausse dans la pioche.
         * On renvoie ensuite la première carte de la pioche si elle n'est
         * pas vide (sinon la méthode renvoie {@code null}).
         * <p>
         * Remarque : la carte n'est pas retirée de la pioche.
         *
         * @return la carte piochée, ou {@code null} si aucune carte disponible
         */
        public Card getCardFromDeck() {
            if (draw.isEmpty()) {
                Collections.shuffle(discard);
                for (Card card : getCardsInDiscard()) {
                    card.moveTo(draw);
                }
            }
            return draw.isEmpty() ? null : draw.getLast();
        }
    
        /**
         * @param cardName nom de la carte à obtenir dans la réserve
         * @return la carte du sommet de la pile de réserve correspondant au nom
         * passé en argument, ou {@code null} si la pile de réserve est vide ou
         * si le nom ne correspond à aucune pile de la réserve.
         */
        public Card getCardFromSupply(String cardName) {
            return game.getCardFromSupply(cardName);
        }
    
        /**
         * Pioche une carte et la place directement dans la main du joueur.
         * <p>
         * Cette méthode fait appel à la méthode {@code getCardFromDeck()} pour piocher
         * une carte et la place dans la main du joueur.
         */
        public Card drawToHand() {
            Card c = getCardFromDeck();
            if (c != null) {
                c.moveTo(hand);
            }
            return c;
        }
    
        /**
         * Renvoie une représentation de l'état du joueur sous forme d'une chaîne
         * de caractères.
         * <p>
         * Cette représentation comporte
         * - le nom du joueur
         * - le nombre d'actions, de pièces et d'achats du joueur
         * - le nombre de cartes dans la pioche et dans la défausse du joueur
         * - la liste des cartes en jeu du joueur
         * - la liste des cartes dans la main du joueur
         * <p>
         * On pourrait par exemple avoir l'affichage suivant:
         * <p>
         * -- Toto --
         * Actions: 2 Money: 4 Buys: 1 Draw: 7 Discard: 3
         * In play: Caravan, Copper, Silver, Copper
         * Hand: Estate, Province
         */
        @Override
        public String toString() {
            String r = String.format("     -- %s --\n", name);
            r += String.format("Actions: %d     Money: %d     Buys: %d     Draw: %d     Discard: %d\n", numberOfActions, money, numberOfBuys, draw.size(), discard.size());
            r += String.format("In play: %s\n", inPlay.toString());
            r += String.format("Hand: %s\n", hand.toString());
            return r;
        }
    
        public boolean isSailorEffectActive() {
            return sailorEffectActive;
        }
    
        public void setSailorEffectActive(boolean b) {
            sailorEffectActive = b;
        }
    
        public String toLog() {
            return "<span class=\"player-name\">" + name + "</span>";
        }
    
        /**
         * Méthode utilitaire pour l'interface graphique.
         * À NE PAS MODIFIER.
         */
        public String toJSON() {
            StringJoiner joiner = new StringJoiner(", ");
            joiner.add(String.format("\"name\": \"%s\"", name));
            joiner.add(String.format("\"actions\": %d", numberOfActions));
            joiner.add(String.format("\"money\": %d", money));
            joiner.add(String.format("\"buys\": %d", numberOfBuys));
            joiner.add(String.format("\"draw\": %s", Utils.toJSON(draw)));
            joiner.add(String.format("\"discard\": %s", Utils.toJSON(discard)));
            joiner.add(String.format("\"in_play\": %s", Utils.toJSON(inPlay)));
            joiner.add(String.format("\"hand\": %s", Utils.toJSON(hand)));
            return "{" + joiner + "}";
        }

        /**
         * Joue une carte de la main du joueur.
         * <p>
         * Cette méthode ne vérifie pas que le joueur a le droit de jouer la
         * carte, ni même que la carte se trouve effectivement dans sa main.
         * La carte est déplacée de la main du joueur dans la liste
         * {@code inPlay} et la méthode {@code play(Player p)} de la
         * carte est exécutée.
         *
         * @param c carte à jouer
         */
        public void playCard(Card c) {
            c.moveTo(inPlay);
            c.play(this);
            afterCardPlayed(c);
        }
        private void afterCardPlayed(Card c) {
            handleCorsair(c);
        }
        private void handleCorsair(Card c) {
            if (!c.hasType(CardType.TREASURE)) return;
            if (!c.hasName("Silver") && !c.hasName("Gold")) return;

            if (corsairTriggeredThisTurn) return;
            if (corsairAttackers.isEmpty()) return;
            if (isAttackBlocked()) return;

            corsairTriggeredThisTurn = true;
            game.moveCardToTrash(c);
        }


        /**
         * Joue une carte de la main du joueur.
         * <p>
         * S'il existe une carte dans la main du joueur dont le nom est
         * égal au paramètre, la carte est jouée à l'aide de la méthode
         * {@code playCard(Card c)}. Si aucune carte ne correspond, la
         * méthode ne fait rien.
         *
         * @param cardName nom de la carte à jouer
         */
        public void playCard(String cardName) {
            for (Card carte : getCardsInHand()) {
                if (cardName.equals(carte.getName())) {
                    playCard(carte);
                }
            }
        }

        public void addCorsairEffect(Player attacker) {
            corsairAttackers.add(attacker);
        }


    
        /**
         * Le joueur gagne une carte et la place dans un emplacement donné (main,
         * défausse, etc.)
         * <p>
         * Si la carte n'est pas {@code null}, elle est déplacée dans l'emplacement
         * indiqué
         *
         * @param gainedCard carte à gagner (éventuellement {@code null})
         */
        public void gainTo(Card gainedCard, List<Card> location) {
            if (gainedCard == null) return;

            if (gainedCard.hasType(CardType.VICTORY)) {
                gainedVictoryThisTurn = true;
            }

            gainedCard.moveTo(location);
            gainedThisTurn.add(gainedCard);

            handleOnGainEffects(gainedCard);
        }
        private void handleOnGainEffects(Card gainedCard) {
            handleBlockade(gainedCard);
            handleSailor(gainedCard);
            handleMonkey(gainedCard);
            handlePirate(gainedCard);
        }
        private void handleBlockade(Card gainedCard) {
            for (Player autre : game.getPlayers()) {
                if (autre == this) continue;

                for (Card c : autre.getCardsInPlay()) {
                    if (c instanceof Blockade b && b.isDurationActive()) {
                        if (gainedCard.getName().equals(b.getCard().getName())) {
                            b.applyAttack(autre, this);
                        }
                    }
                }
            }
        }
        private void handleSailor(Card gainedCard) {
            if (!sailorEffectActive || sailorUsedThisTurn) return;
            if (!gainedCard.hasType(CardType.DURATION)) return;

            String choix = choose(
                    "Jouer la carte Duration ?",
                    new ArrayList<>(),
                    List.of(new Button("y", "y"), new Button("n", "n")),
                    false
            );

            if (choix.equals("BUTTON:y")) {
                sailorUsedThisTurn = true;
                gainedCard.moveTo(inPlay);
                gainedCard.play(this);
            }
        }
        private void handleMonkey(Card gainedCard) {
            for (Player other : game.getPlayers()) {
                if (other == this) continue;

                Player right = game.getRightPlayer(other);

                if (right == this) {
                    for (Card c : other.getCardsInPlay()) {
                        if (c.hasName("Monkey") && c.isDurationActive()) {
                            other.drawToHand();
                        }
                    }
                }
            }
        }
        private void handlePirate(Card gainedCard) {
            if (!gainedCard.hasType(CardType.TREASURE)) return;

            for (Player player : game.getPlayers()) {

                Card pirate = player.getCardsInHand().stream()
                        .filter(c -> c.hasName("Pirate"))
                        .findFirst()
                        .orElse(null);

                if (pirate != null) {
                    Card choix = player.chooseCardFromHand(
                            "Jouer Pirate ?",
                            c -> c.hasName("Pirate"),
                            true
                    );

                    if (choix != null) {
                        player.playCard(choix);
                        break;
                    }
                }
            }
        }

    
        public void moveToIslandMat(Card c) {
            c.moveTo(islandMat);
        }
    
        public boolean hasGainedVictoryThisTurn() {
            return gainedVictoryThisTurn;
        }
    
        /**
         * Attend une entrée de la part du joueur (au clavier) et renvoie le choix
         * du joueur.
         * <p>
         * La méthode lit l'entrée clavier jusqu'à ce qu'un choix valide
         * soit entré par l'utilisateur sous la forme d'une chaîne de caractères
         * {@code <TYPE>:<VALEUR>} (par exemple {@code "HAND:Caravan"})
         * correspondant à un élément de {@code choices} ou éventuellement la chaîne
         * vide si l'utilisateur est autorisé à passer. Lorsqu'un choix valide est
         * obtenu, il est renvoyé.
         * <p>
         * Exemple d'utilisation pour demander à un joueur de choisir le nom d'une
         * carte de sa main (ici il n'a pas le droit de passer s'il a au moins une carte
         * en main). Dans l'exemple la méthode renvoie une chaîne de caractères de la
         * forme {@code "HAND:<cardName>"} où {@code <cardName>} est le nom de la carte
         * choisie par le joueur parmi les cartes de sa main.
         *
         * <pre>
         * {@code
         * List<String> choices = new ArrayList<>();
         * for (Card c : hand) {
         *     choices.add("HAND:" + c.getName());
         * }
         * String choice = p.choose("Choose a card", choices, new ArrayList<>(), false);
         * }
         * </pre>
         *
         * @param instruction message à afficher à l'écran pour indiquer au joueur
         *                    la nature du choix qui est attendu
         * @param choices     une liste de {@code String} correspondant aux
         *                    choix valides attendus du joueur.
         * @param buttons     une liste de boutons à afficher à l'écran. Chaque bouton
         *                    correspond à une option de choix qui sera ajoutée à la
         *                    liste des choix valides ({@code "BUTTON:<value>"}).
         * @param canPass     booléen indiquant si le joueur a le droit de passer sans
         *                    faire de choix. S'il est autorisé à passer, c'est la
         *                    chaîne de caractères vide {@code ""} qui signifie qu'il
         *                    désire passer. Remarque : si aucun choix valide n'est
         *                    fourni (la liste {@code choices} est vide), le joueur est
         *                    automatiquement autorisé à passer même si {@code canPass}
         *                    est faux.
         * @return l'objet {@code String} correspondant au choix effectué par
         * l'utilisateur (un élément de {@code choices} ou une chaîne de la
         * forme {@code "BUTTON:<value>"} correspondant à un bouton de
         * {@code buttons} ou éventuellement {@code ""}, si l'utilisateur a
         * choisi de passer.
         */
        public String choose(String instruction, List<String> choices, List<Button> buttons, boolean canPass) {
            // Ajout des options correspondant aux boutons
            for (Button b : buttons) {
                choices.add("BUTTON:" + b.value());
            }
            // Si aucun choix disponible, le joueur est autorisé à passer
            if (choices.isEmpty()) {
                canPass = true;
            }
            // Si le joueur peut passer, on ajoute l'option ""
            if (canPass) {
                choices.add("");
            }
            // Lit l'entrée de l'utilisateur jusqu'à obtenir un choix valide
            while (true) {
                game.prompt(instruction, choices, buttons, getIndex());
                String input = game.readLine();
                if (choices.contains(input)) {
                    return input;
                }
            }
        }
    
    
        /**
         * Attend une entrée de la part du joueur et renvoie le choix du joueur.
         * <p>
         * Dans cette méthode, la liste des choix est donnée sous la forme d'un prédicat
         * permettant de filtrer les cartes de la main du joueur. Le résultat renvoyé
         * est la carte choisie ou {@code null} si le joueur a choisi de passer.
         * <p>
         * La méthode commence par construire une liste de tous les noms des cartes
         * dans {@code hand} qui vérifient le prédicat, puis appelle la méthode
         * {@code choose} pour faire choisir un nom parmi cette liste à l'utilisateur.
         * <p>
         * Exemple d'utilisation pour faire choisir le nom d'une carte Action de sa
         * main à un joueur (dans cet exemple le joueur n'a pas le droit de passer
         * s'il a au moins une carte Action en main, mais la méthode peut quand
         * même renvoyer {@code null} s'il n'a aucune carte Action en main) :
         *
         * <pre>
         * Card choice = p.chooseCardFromHand(
         *         "Choose an Action card",
         *         c -> c.hasType(CardType.ACTION),
         *         false);
         * </pre>
         *
         * @param instruction message à afficher à l'écran pour indiquer au joueur
         *                    la nature du choix qui est attendu
         * @param filter      prédicat permettant de filtrer les cartes de la main
         *                    du joueur. Seules les cartes pour lesquelles le prédicat
         *                    renvoie {@code true} seront considérées comme choix
         *                    valides.
         * @param canPass     booléen indiquant si le joueur a le droit de passer sans
         *                    faire de choix.
         * @return la carte choisie par le joueur ou {@code null} si le joueur a choisi
         * de passer ou s'il n'avait aucune carte valide dans sa main.
         */
        public Card chooseCardFromHand(String instruction, Predicate<Card> filter, boolean canPass) {
            // ajout des options correspondant aux cartes de la liste
            List<String> choices = hand.stream().filter(filter).map(c -> "HAND:" + c.getName()).collect(Collectors.toList());
            String choice = choose(instruction, choices, new ArrayList<>(), canPass);
            if (choice.startsWith("HAND:")) {
                return hand.stream().filter(c -> c.hasName(choice.split(":")[1])).findFirst().orElse(null);
            }
            return null;
        }
    
        /**
         * Version de la méthode {@code chooseCardFromHand} sans prédicat. Toutes les
         * cartes de la main du joueur sont considérées comme choix valides.
         *
         * @param instruction
         * @param canPass
         * @return
         */
        public Card chooseCardFromHand(String instruction, boolean canPass) {
            return chooseCardFromHand(instruction, c -> true, canPass);
        }
    
        /**
         * Attend une entrée de la part du joueur et renvoie le choix du joueur.
         * <p>
         * Cette méthode est similaire à {@code chooseCardFromHand} mais elle fait
         * choisir une carte parmi les cartes disponibles dans la réserve du jeu
         * (uniquement les piles de réserve contenant au moins une carte).
         * <p>
         * Exemple d'utilisation pour faire choisir une carte sur le dessus d'une pile
         * de réserve qui coûte 4 pièces ou moins (dans cet exemple le joueur est
         * autorisé à passer s'il ne veut pas choisir de carte) :
         *
         * <pre>
         * Card choice = p.chooseCardFromSupply(
         *         "Choose a card costing up to 4",
         *         c -> c.getCost() <= 4,
         *         true);
         * </pre>
         *
         * @param instruction message à afficher à l'écran pour indiquer au joueur
         *                    la nature du choix qui est attendu
         * @param filter      prédicat permettant de filtrer les cartes disponibles dans
         *                    la réserve du jeu. Seules les cartes pour lesquelles le
         *                    prédicat renvoie {@code true} seront considérées comme
         *                    choix valides.
         * @param canPass     booléen indiquant si le joueur a le droit de passer sans
         *                    faire de choix.
         * @return la carte du dessus de la pile de réserve choisie par le joueur ou
         * {@code null} si le joueur a choisi de passer ou s'il n'avait aucune
         * carte valide dans sa main.
         */
        public Card chooseCardFromSupply(String instruction, Predicate<Card> filter, boolean canPass) {
            List<String> choices = game.getAvailableSupplyCards().stream().filter(filter).map(c -> "SUPPLY:" + c.getName()).collect(Collectors.toList());
    
            String choice = choose(instruction, choices, new ArrayList<>(), canPass);
            if (choice.startsWith("SUPPLY:")) {
                return getCardFromSupply(choice.split(":")[1]);
            }
            return null;
        }
    
        public List<Card> getDraw(){
            return draw;
        }
    
        public List<Card> getGainedLastTurn() {
            return new ArrayList<>(gainedLastTurn);
        }
    
        /**
         * Demande au joueur de choisir une carte parmi une liste passée en argument.
         *
         * @param instruction message à afficher à l'écran pour indiquer au joueur la
         *                    nature du choix qui est attendu
         * @param cards       liste des cartes parmi lesquelles le joueur doit choisir.
         *                    Pour chaque carte de la liste, un bouton portant le nom de
         *                    la carte est affiché à l'écran.
         * @param canPass     booléen indiquant si le joueur a le droit de passer sans
         *                    faire de choix.
         * @return la carte choisie par le joueur ou {@code null} si le joueur a choisi
         * de passer ou si la liste de cartes était vide.
         */
        public Card chooseCardFromButtons(String instruction, List<Card> cards, boolean canPass) {
            // liste de noms de cartes
            List<Button> buttons = new ArrayList<>();
            // ajout des options correspondant aux cartes de la liste
            for (Card c : cards)
                buttons.add(new Button(c.getName(), c.getName()));
    
            String choice = choose(instruction, new ArrayList<>(), buttons, canPass);
            if (choice.startsWith("BUTTON:")) {
                for (Card c : cards) {
                    if (c.hasName(choice.split(":")[1])) {
                        return c;
                    }
                }
            }
            return null;
        }
    
        public List<Card> getDiscard() {
            return discard;
        }
    
        /**
         * Demande au joueur de choisir une option parmi une liste de boutons affichés à
         * l'écran.
         *
         * @param instruction message à afficher à l'écran pour indiquer au joueur la
         *                    nature du choix qui est attendu
         * @param buttons     liste des boutons à afficher à l'écran. Chaque bouton
         *                    correspond à une option de choix qui sera ajoutée à la
         *                    liste des choix valides ({@code "BUTTON:<value>"}).
         * @param canPass     booléen indiquant si le joueur a le droit de passer sans
         *                    faire de choix.
         * @return la valeur du bouton choisi par le joueur ou {@code null} si le joueur
         * a choisi de passer ou si la liste de boutons était vide.
         */
        public String chooseStringFromButtons(String instruction, List<Button> buttons, boolean canPass) {
            String choice = choose(instruction, new ArrayList<>(), buttons, canPass);
            if (choice.startsWith("BUTTON:")) {
                return choice.split(":")[1];
            }
            return null;
        }
    
        /**
         * Ajoute un message dans le log du jeu qui est affiché dans l'interface
         * graphique.
         *
         * @param message message à ajouter au log du jeu (peut contenir du HTML pour le
         *                formatage)
         */
        public void log(String message) {
            game.log(message);
        }
    
        public void addEmbargoTokenToSupply(String cardName) {
            for (SupplyPile pile : game.getSupplyPiles()) {
                if (pile.getName().equals(cardName)) {
                    pile.addEmbargoToken();
                }
            }
        }
    
        public void applyEmbargoTokens(String cardName) {
            for (SupplyPile pile : game.getSupplyPiles()) {
                if (pile.getName().equals(cardName)) {
                    for (int i = 0; i < pile.getEmbargoTokens(); i++) {
                        gainTo(getCardFromSupply("Curse"), discard);
                    }
                }
            }
        }
    
        /**
         * Exécute le tour d'un joueur
         * <p>
         * Cette méthode exécute successivement les phases du tour d'un joueur:
         * <p>
         * 1. (Préparation) initialise les compteurs d'actions, d'achats et d'argent du
         * joueur
         * <p>
         * 2. (Action, Trésor et Achat) Le joueur peut jouer des cartes Action et Trésor
         * de sa main, et acheter des cartes de la réserve. Cependant, dès qu'il joue
         * une carte Trésor, il ne peut plus jouer de carte Action pendant le reste de
         * son tour. De même, dès qu'il achète une carte, il ne peut plus jouer de carte
         * Action ni de carte Trésor pendant le reste de son tour.
         * <p>
         * Le joueur peut passer pour terminer son tour. Pour fluidifier le jeu, le tour
         * se termine également automatiquement lorsque le joueur n'a plus d'achat
         * disponible.
         */
        public void playTurn() {
            money = 0;
            numberOfBuys = 1;
            numberOfActions = 1;
            corsairTriggeredThisTurn = false;
            applyDurations();

            boolean passeTour = false;
            boolean peutJouerCarteMain = true;
            boolean peutJouerCarteAction = true;

            while (!passeTour && numberOfBuys >= 1) {
                List<String> choixPossibles = buildChoices(peutJouerCarteMain, peutJouerCarteAction);

                String choix = choose("Jouez !", choixPossibles, new ArrayList<>(), true);

                if (choix.equals("")) {
                    passeTour = true;
                } else if (choix.startsWith("HAND:")) {
                    Card played = playFromHand(choix);
                    if (played != null) {
                        if (played.hasType(CardType.ACTION)) {
                            numberOfActions--;
                        } else if (played.hasType(CardType.TREASURE)) {
                            peutJouerCarteAction = false;
                        }
                    }
                } else if (choix.startsWith("SUPPLY:")) {
                    buyCard(choix);
                    peutJouerCarteMain = false;
                }
            }
        }
        private Card playFromHand(String choix) {
            String nomCarte = choix.split(":")[1];

            Card carte = hand.stream()
                    .filter(c -> c.getName().equals(nomCarte))
                    .findFirst()
                    .orElse(null);

            if (carte == null) return null;

            playCard(carte);
            return carte;
        }
        private void buyCard(String choix) {
            String nomCarte = choix.split(":")[1];

            numberOfBuys--;

            Card carte = getCardFromSupply(nomCarte);
            money -= carte.getCost();

            gainTo(carte, discard);
            applyEmbargoTokens(nomCarte);
        }
        private List<String> buildChoices(boolean canPlayHand, boolean canPlayAction) {
            List<String> choix = new ArrayList<>();

            for (Card card : game.getAvailableSupplyCards()) {
                if (card.getCost() <= money) {
                    choix.add("SUPPLY:" + card.getName());
                }
            }

            if (canPlayHand) {
                for (Card card : hand) {
                    if (card.hasType(CardType.TREASURE) ||
                            (card.hasType(CardType.ACTION) && canPlayAction && numberOfActions > 0)) {
                        choix.add("HAND:" + card.getName());
                    }
                }
            }

            return choix;
        }
        private void applyDurations() {
            List<Card> durations = getCardsInPlay().stream()
                    .filter(c -> c.hasType(CardType.DURATION))
                    .toList();

            for (Card c : durations) {
                c.playDuration(this);
            }
        }
        /**
         * Fin du tour du joueur
         * <p>
         * Cette méthode exécute la phase de "Clean-up" à la fin du tour d'un joueur:
         * - Les compteurs d'actions, argent et achats du joueur sont remis à 0
         * - Les cartes en main et en jeu sont défaussées (sauf les cartes Duration qui
         * ont encore un effet)
         * - Le joueur pioche les cartes de sa prochaine main (normalement 5 cartes,
         * mais parfois moins selon les effets de certaines cartes)
         */
        public void cleanup() {
            money = 0;
            numberOfBuys = 0;
            numberOfActions = 0;
    
            for (Card c : getCardsInHand()) {
                c.moveTo(discard);
            }
    
            for (Card c : getCardsInPlay()) {
                if (c instanceof Treasury && !hasGainedVictoryThisTurn()) {
    
                    String choix = choose("Remettre Treasury sur la pioche ?", new ArrayList<>(), List.of(new Button("y", "y"), new Button("n", "n")), false);
    
                    if (choix.equals("BUTTON:y")) {
                        c.moveTo(draw);
                        continue;
                    }
                }
                if (!c.hasType(CardType.DURATION) || !c.isDurationActive()) {
                    c.moveTo(discard);
                }
            }
            int cardsToDraw = drawReducedNextTurn ? 3 : 5;
            drawReducedNextTurn = false;

            for (int i = 0; i < cardsToDraw; i++) {
                drawToHand();
            }

            if (isExtraTurn) {
                endExtraTurn();
            }
            sailorEffectActive = false;
            sailorUsedThisTurn = false;

            corsairTriggeredThisTurn = false;
    
            gainedLastTurn = new ArrayList<>(gainedThisTurn);
            gainedThisTurn.clear();
    
        }
        public void removeCorsairEffect(Player attacker) {
            corsairAttackers.remove(attacker);
        }
        public Card drawTopCard() {
            Card c = getCardFromDeck();
            if (c != null) {
                draw.removeLast();
            }
            return c;
        }
    
        public void applyAttackToOtherPlayers(Card attackCard) {
            for (Player other : game.getPlayers()) {
                if (other != this && !other.isAttackBlocked()) {
                    attackCard.applyAttack(this, other);
                }
            }
        }
    
        public void moveToNativeVillageMat(Card c) {
            c.moveTo(nativeVillageMat);
        }
    }
