package patterns.strategy.date;

public class Date {
    public final int day, month, year;
    private final DateFormatter formatter; // algorithm which defines how to format a date

    public Date(int day, int month, int year, DateFormatter formatter) {
        this.day = day;
        this.month = month;
        this.year = year;
        this.formatter = formatter;
    }

    public String toString() {
        return formatter.format(this);
    }
}
