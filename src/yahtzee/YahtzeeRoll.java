package yahtzee;

import java.util.Arrays;

// Refer to https://en.wikipedia.org/wiki/Yahtzee for scoring rules

public class YahtzeeRoll {
    private String forUseByToStringOnlyDoNotUseInYourMethods;

    // You will need to create your own private variable(s) and store the values of
    // the dice into those variables.
    // You can (and should) use an array for this.
    private int[] diceRoll;

    private int count1 = 0;
    private int count2 = 0;
    private int count3 = 0;
    private int count4 = 0;
    private int count5 = 0;
    private int count6 = 0;

    public YahtzeeRoll(int d0, int d1, int d2, int d3, int d4) {
        forUseByToStringOnlyDoNotUseInYourMethods = d0 + " " + d1 + " " + d2 + " " + d3 + " " + d4;
        // Be sure to store the values of d0 through d4 into whatever private
        // variable(s) you created above.
        diceRoll = new int[] { d0, d1, d2, d3, d4 };
        Arrays.sort(diceRoll);
        setCounts();
    }

    public int aces() {
        // count of aces
        int result = 0;
        if (count1 > 0) {
            result = count1;
        }
        return result;
    }

    public int twos() {
        // count of twos times 2
        int result = 0;
        if (count2 > 0) {
            result = count2 * 2;
        }
        return result;
    }

    public int threes() {
        // count of threes times three
        int result = 0;
        if (count3 > 0) {
            result = count3 * 3;
        }
        return result;
    }

    public int fours() {
        // count of fours times four
        int result = 0;
        if (count4 > 0) {
            result = count4 * 4;
        }
        return result;
    }

    public int fives() {
        // count of fives times five
        int result = 0;
        if (count5 > 0) {
            result = count5 * 5;
        }
        return result;
    }

    public int sixes() {
        // count of sixes times six
        int result = 0;
        if (count6 > 0) {
            result = count6 * 6;
        }
        return result;
    }

    public int chance() {
        // sum of all dice
        int result = 0;
        for (int i = 0; i <= diceRoll.length - 1; i++) {
            result += diceRoll[i];
        }
        return result;
    }

    public int threeOfAKind() {
        // if 3 of the same dice, then add the sum of all
        int result = 0;
        if (count1 >= 3 || count2 >= 3 || count3 >= 3 || count4 >= 3 || count5 >= 3 || count6 >= 3) {
            for (int i = 0; i <= diceRoll.length - 1; i++) {
                result += diceRoll[i];
            }
        }
        return result;
    }

    public int fourOfAKind() {
        // if 4 of the same dice, then add the sum of all
        int result = 0;
        if (count1 >= 4 || count2 >= 4 || count3 >= 4 || count4 >= 4 || count5 >= 4 || count6 >= 4) {
            for (int i = 0; i <= diceRoll.length - 1; i++) {
                result += diceRoll[i];
            }
        }
        return result;
    }

    public int fullHouse() {
        // 3 of one number and 2 of another, scores 25
        int result = 0;
        if ((count1 == 3 || count2 == 3 || count3 == 3 || count4 == 3 || count5 == 3 || count6 == 3) &&
                (count1 == 2 || count2 == 2 || count3 == 2 || count4 == 2 || count5 == 2 || count6 == 2)) {
            result = 25;
        }
        return result;
    }

    public int smallStraight() {
        // 4 sequential dice, scores 30
        for (int i = 0; i < diceRoll.length - 1; i++) {
            if (diceRoll[1] == 2 && diceRoll[2] == 3 && diceRoll[3] == 4 && diceRoll[4] == 5) {
                return 30;
            } else if (diceRoll[1] == 3 && diceRoll[2] == 4 && diceRoll[3] == 5
                    && diceRoll[4] == 6) {
                return 30;
            } else if (diceRoll[0] == 1 && diceRoll[1] == 2 && diceRoll[2] == 3
                    && diceRoll[3] == 4) {
                return 30;
            } else if ((diceRoll[0] == 1 && diceRoll[4] == 4)
                    && (count1 == 2 || count2 == 2 || count3 == 2 || count4 == 2)) {
                return 30;
            } else if ((diceRoll[0] == 2 && diceRoll[4] == 5)
                    && (count2 == 2 || count3 == 2 || count4 == 2 || count5 == 2)) {
                return 30;
            } else if ((diceRoll[0] == 3 && diceRoll[4] == 5)
                    && (count3 == 2 || count4 == 2 || count5 == 2 || count6 == 2)) {
                return 30;
            }
        }
        return 0;
    }

    public int largeStraight() {
        // 5 sequential dice, sum 40
        for (int i = 0; i < diceRoll.length - 1; i++) {
            if (diceRoll[0] == 1 && diceRoll[1] == 2 && diceRoll[2] == 3 && diceRoll[3] == 4 && diceRoll[4] == 5) {
                return 40;
            } else if (diceRoll[0] == 2 && diceRoll[1] == 3 && diceRoll[2] == 4 && diceRoll[3] == 5
                    && diceRoll[4] == 6) {
                return 40;
            }
        }
        return 0;
    }

    public int yahtzee() {
        // all five dice the same, score 50
        if (count1 == 5 || count2 == 5 || count3 == 5 || count4 == 5 || count5 == 5 || count6 == 5) {
            return 50;
        }
        return 0;
    }

    // New method to take counts each of the numbers
    private void setCounts() {
        for (int i = 0; i <= diceRoll.length - 1; i++) {
            switch (diceRoll[i]) {
                case 1:
                    count1++;
                    break;
                case 2:
                    count2++;
                    break;
                case 3:
                    count3++;
                    break;
                case 4:
                    count4++;
                    break;
                case 5:
                    count5++;
                    break;
                case 6:
                    count6++;
                    break;
            }
        }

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
