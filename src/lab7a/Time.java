package lab7a;

public class Time implements Comparable<Time> {
    private int hour;
    private int min;
    private boolean pm;

    public Time(int hour, int min, boolean pm) {
        this.hour = hour;
        this.min = min;
        this.pm = pm;
    }

    public int compareTo(Time otherTime) {
        int result;

        result = Boolean.compare(this.pm, otherTime.pm);

        // If the hour is the same for both times, result will be 0 and we need to
        // consider the minutes
        if (result == 0) {
            // if (hour == 12) {
            // result = -1;
            // result = -result;
            // } else {
            result = this.hour - otherTime.hour;
            // }
        }
        if (result == 0) {
            result = this.min - otherTime.min;
        }

        return result;
    }

    public String toString() {
        String timeOfDay = "";

        if (pm) {
            timeOfDay = "pm";
        } else {
            timeOfDay = "am";
        }

        return String.format("%d:%02d %s", hour, min, timeOfDay);
    }
}
