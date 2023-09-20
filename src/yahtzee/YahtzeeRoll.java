package yahtzee;

// Refer to https://en.wikipedia.org/wiki/Yahtzee for scoring rules

public class YahtzeeRoll {
    private String forUseByToStringOnlyDoNotUseInYourMethods;
    // You will need to create your own private variable(s) and store the values of
    // the dice into those variables.
    // You can (and should) use an array for this.

    public YahtzeeRoll(int d0, int d1, int d2, int d3, int d4) {
        forUseByToStringOnlyDoNotUseInYourMethods = d0 + " " + d1 + " " + d2 + " " + d3 + " " + d4;
        // Be sure to store the values of d0 through d4 into whatever private
        // variable(s) you created above.
    }

    public int aces() {
        return -1;
    }

    public int twos() {
        return -1;
    }

    public int threes() {
        return -1;
    }

    public int fours() {
        return -1;
    }

    public int fives() {
        return -1;
    }

    public int sixes() {
        return -1;
    }

    public int chance() {
        return -1;
    }

    public int threeOfAKind() {
        return -1;
    }

    public int fourOfAKind() {
        return -1;
    }

    public int fullHouse() {
        return -1;
    }

    public int smallStraight() {
        return -1;
    }

    public int largeStraight() {
        return -1;
    }

    public int yahtzee() {
        return -1;
    }

    public String toString() {
        String result;
        result = "Roll: " + forUseByToStringOnlyDoNotUseInYourMethods + "\n" +
                "Upper Section\n" +
                "Aces: " + aces() + "\n" +
                "Twos: " + twos() + "\n" +
                "Threes: " + threes() + "\n" +
                "Fours: " + fours() + "\n" +
                "Fives: " + fives() + "\n" +
                "Sixes: " + sixes() + "\n" +
                "Lower section\n" +
                "Three of a Kind: " + threeOfAKind() + "\n" +
                "Four of a Kind: " + fourOfAKind() + "\n" +
                "Full House: " + fullHouse() + "\n" +
                "Small Straight: " + smallStraight() + "\n" +
                "Large Straight: " + largeStraight() + "\n" +
                "Yahtzee: " + yahtzee() + "\n" +
                "Chance: " + chance();
        return result;
    }
}
