package cscmatch;

public class Compatibility implements Comparable<Compatibility> {
    private Member otherMbr;
    private int score;

    public Compatibility(Member myMbr, Member otherMbr) {
        this.otherMbr = otherMbr;
        // computing score
        // compare by levels
        // loop through interests
        for (Interest otherMbrIntr : otherMbr) {
            if (myMbr.findInterest(otherMbrIntr.getTopic()) != null) {
                // System.out.println(otherMbrIntr.getTopic());
                // System.out.println(otherMbrIntr.getTopic());
                Interest myMbrIntr = myMbr.findInterest(otherMbrIntr.getTopic());
                // if they have the same interest, multiply
                int result = myMbrIntr.getLevel() * otherMbrIntr.getLevel();
                score = score + result;
            } else {
                // if they have different interests, divide the other members interest by 2
                int result = otherMbrIntr.getLevel() / 2;
                // store value in the score variable
                score = score + result;
            }
        }
    }

    public int getScore() {
        return score;
    }

    public Member getOtherMbr() {
        return otherMbr;
    }

    public String toString() {
        String result = "Member: " + otherMbr.getName() + ", Score: " + score;
        return result;
    }

    public int compareTo(Compatibility otherCmpt) {
        // sort from the largest score to the smallest score
        int result;
        result = otherCmpt.getScore() - this.score;
        if (result == 0) {
            // if 2 scores are the same, sort alphabetically based on the otherMbr name
            result = this.otherMbr.getName().compareTo(otherMbr.getName());
        }
        return result;
    }
}
