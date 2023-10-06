// You must makes changes to this file.
// You must use the provided CircularlyLinkedList class to store the players.

package lcr;

// import lab3b.Day;

public class Game {
    // The number of chips due to players rolling center
    private int pot = 0;
    // The number of players who currently have 1 or more chips.
    private int activePlayers;
    // A circular linked list of all players.
    private CircularlyLinkedList<Player> playerList = new CircularlyLinkedList<>();
    private LCRDie die = new LCRDie();

    // You should not need to make any changes in the constructor.
    public Game(int numberOfPlayers) {
        activePlayers = numberOfPlayers;
        // Create Player objects and add them to the playerList
        for (int i = 1; i <= numberOfPlayers; i++) {
            Player p = new Player(i);
            playerList.addLast(p);
        }
    }

    // You must make changes in the play method
    public Player play() {
        System.out.println(this);
        Player rightPlayer = playerList.last();
        Player currentPlayer = playerList.first();
        playerList.rotate();
        Player leftPlayer = playerList.first();
        // Add a loop here that calls takeTurn repeatedly, rotating through players each
        // time, until only one player remains.
        while (activePlayers != 1) {
            // for (int i = 0; i < 5; i++) {
            takeTurn(currentPlayer, leftPlayer, rightPlayer);
            rightPlayer = playerList.last();
            currentPlayer = playerList.first();
            playerList.rotate();
            leftPlayer = playerList.first();
        }
        // Replace the following with logic that determines which player that won and
        // return that player.
        return playerList.first();
    }

    // You must make changes in the takeTurn method.
    private void takeTurn(Player current, Player left, Player right) {
        // If the current player has no chips, return immediately
        if (current.getChips() == 0) {
            return;
        }

        // Add logic here to take a complete turn for the player. A complete turn
        // includes handling 1, 2, or 3 rolls of the die depending on how many chips the
        // player currently has.
        int rolls = current.getChips();
        if (current.getChips() >= 3) {
            rolls = 3;
        }

        System.out.print(current.toString());
        for (int i = 0; i < rolls; i++) {
            System.out.print(die.toString());
            die.roll();
            if (die.isDot()) {
                if (pot >= 1) {
                    current.addChip();
                }
            }
            if (die.isCenter()) {
                pot++;
                current.subtractChip();
                if (current.getChips() == 0) {
                    activePlayers--;
                }
            }
            if (die.isLeft()) {
                left.addChip();
                current.subtractChip();
                if (current.getChips() == 0) {
                    activePlayers--;
                }
            }
            if (die.isRight()) {
                right.addChip();
                current.subtractChip();
                if (current.getChips() == 0) {
                    activePlayers--;
                }
            }
        }

        // Leave this as the last line to show the game state at this end of this turn
        System.out.println();
        System.out.println(this);
    }

    // Do not make any changes in toString.
    public String toString() {
        return "Pot: " + pot + ", Active: " + activePlayers + ", Players: " + playerList;
    }
}
