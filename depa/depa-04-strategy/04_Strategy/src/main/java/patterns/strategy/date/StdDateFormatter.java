package patterns.strategy.date;

public class StdDateFormatter implements DateFormatter {

    @Override
    public String format(Date d) {
        return d.day + "." + d.month + "." + d.year;
    }

}
