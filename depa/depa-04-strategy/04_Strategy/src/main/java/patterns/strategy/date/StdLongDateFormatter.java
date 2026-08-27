package patterns.strategy.date;

public class StdLongDateFormatter implements DateFormatter {

    @Override
    public String format(Date d) {
        String weekday = switch (getWeekDay(d)) {
            case 0 -> "Sonntag";
            case 1 -> "Montag";
            case 2 -> "Dienstag";
            case 3 -> "Mittwoch";
            case 4 -> "Donnerstag";
            case 5 -> "Freitag";
            case 6 -> "Samstag";
            default -> null;
        };

        return String.format("%s, %02d.%02d.%d", weekday, d.day, d.month, d.year);
    }

    private int getWeekDay(Date d) {
        int m = d.month, y = d.year;

        if (m < 3) {
            y--;
        }
        m = (m + 9) % 12;
        int w = y * 1461 / 4 + (m * 153 + 2) / 5 + d.day - (y / 100 * 3 - 5) / 4;
        return w % 7;
    }

}
