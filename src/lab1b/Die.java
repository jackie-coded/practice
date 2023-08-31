package lab1b;

public class Die {
    private int smallest;
    private int largest;
    private int value;

    public Die(int smallest, int largest) {
        this.smallest = smallest;
        this.largest = largest;
        roll();
    }

    public Die() {
        // smallest = 1;
        // largest = 6;
        // roll();
        this(1, 6); // this is how you call another constructor
    }

    public int getValue() {
        return value;
    }

    public void roll() {
        value = smallest + (int) (Math.random() * (largest - smallest + 1));
    }

}
