package lab7a;

public class Ticket implements Comparable<Ticket> {
    private char row;
    private int column;

    public Ticket(char row, int column) {
        this.row = row;
        this.column = column;
    }

    public int compareTo(Ticket otherTicket) {
        int result;

        result = this.row - otherTicket.row;

        // If the hour is the same for both times, result will be 0 and we need to
        // consider the minutes
        if (result == 0) {
            result = this.row - otherTicket.row;
        }

        if (result == 0) {
            result = this.column - otherTicket.column;
        }

        return result;
    }

    public String toString() {
        return String.format("%c-%d", row, column);
    }
}
