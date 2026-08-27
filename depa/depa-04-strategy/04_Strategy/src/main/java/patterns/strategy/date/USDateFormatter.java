package patterns.strategy.date;

public class USDateFormatter implements DateFormatter {

    @Override
    public String format(Date d) {
        return d.month + "/" + d.day + "/" + d.year;
    }

}
