package patterns.strategy.date;

import java.time.LocalDate;

public class DateTest {

    public static void main(String[] args) throws Exception {
        DateFormatter formatter = (DateFormatter) Class.forName(args[0]).getDeclaredConstructor().newInstance();

        LocalDate today = LocalDate.now();
        var day = today.getDayOfMonth();
        var month = today.getMonthValue();
        var year = today.getYear();

        Date d = new Date(day, month, year, formatter);
        System.out.println("Date: " + d.toString());
    }

}
