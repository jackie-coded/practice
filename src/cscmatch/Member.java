package cscmatch;

public class Member {
    public static final int MIN_YEAR = 1;
    public static final int MAX_YEAR = 5;
    private String name;
    private int year;

    public Member(String name, int year) {
        setName(name);
        setYear(year);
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
        String result = "Name: " + name + ", Year: " + year;
        return result;
    }
}
