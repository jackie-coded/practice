// You must makes changes to this file.
// You must use the provided CircularlyLinkedList class to store the players.

package lcr;

public class Game {
    // The number of chips due to players rolling center
    private int pot = 0;
    // The number of players who currently have 1 or more chips.
    private int activePlayers;
    // A circular linked list of all players.
    private CircularlyLinkedList<Player> playerList = new CircularlyLinkedList<>();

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
        // Add a loop here that calls takeTurn repeatedly, rotating through players each
        // time, until only one player remains.
        takeTurn(null, null, null);
        // Replace the following with logic that determines which player that won and
        // return that player.
        return null;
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

        // Leave this as the last line to show the game state at this end of this turn
        System.out.println(this);
    }

    // Do not make any changes in toString.
    public String toString() {
        return "Pot: " + pot + ", Active: " + activePlayers + ", Players: " + playerList;
    }
}
