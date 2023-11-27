package cscmatch;

import java.io.Serializable;
import java.util.Iterator;
import positionallist.*;

public class Member implements Iterable<Interest>, Serializable {
    public static final int MIN_YEAR = 1;
    public static final int MAX_YEAR = 5;
    private String name;
    private int year;

    private PositionalList<Interest> intrList;

    public Member(String name, int year) {
        setName(name);
        setYear(year);
        intrList = new LinkedPositionalList<Interest>();
    }

    public static String validateName(String name) {
        if (name == null) {
            return "Name may not be null";
        }
        if (name.isBlank()) {
            return "Name may not be blank";
        }
        return null;
    }

    public static String validateYear(int year) {
        if (year < MIN_YEAR || year > MAX_YEAR) {
            return "Year " + year + " is invalid; please specify between " + MIN_YEAR + "-" + MAX_YEAR;
        }
        return null;
    }

    public void setName(String name) {
        String errMsg = validateName(name);
        if (errMsg != null) {
            throw new IllegalArgumentException(errMsg);
        }
        this.name = name;
    }

    public void setYear(int year) {
        String errMsg = validateYear(year);
        if (errMsg != null) {
            throw new IllegalArgumentException(errMsg);
        }
        this.year = year;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    public String toString() {
        String result = "";
        result = "Name: " + name + ", Year: " + year + "\n";
        for (Interest intr : intrList) {
            result += "  " + intr.getTopic() + ": " + intr.getLevel() + "\n";
        }
        return result;
    }

    public Interest addInterest(String topic, int level) {
        Interest interest = new Interest(topic, level);
        // call iter
        Iterator<Interest> iter = intrList.iterator();
        // loop through interests
        while (iter.hasNext()) {
            Interest interest1 = iter.next();
            // if topic already exists
            if (interest1.getTopic().equals(topic)) {
                // remove both interests
                iter.remove();
            }
        }
        // add back new interest and level
        intrList.addOrdered(interest);
        return interest;
    }

    public Interest findInterest(String topic) {
        for (Interest intr : intrList) {
            if (intr.getTopic().equals(topic)) {
                return intr;
            }
        }
        return null;
    }

    public Iterator<Interest> iterator() {
        return intrList.iterator();
    }
}
