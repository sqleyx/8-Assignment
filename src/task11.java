import java.util.*;
import java.time.*;
import java.time.format.TextStyle;

class Date implements Comparable<Date> {
    int day, month, year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean isValidDate() {
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    void updateDate(int d, int m, int y) {
        LocalDate date;

        try {
            date = LocalDate.of(y, m, d);
            day = d;
            month = m;
            year = y;
            System.out.println("Date updated!");
        } catch (Exception e) {
            System.out.println("Invalid date!");
        }
    }

    String getDayOfWeek() {
        LocalDate date = LocalDate.of(year, month, day);
        return date.getDayOfWeek().getDisplayName(
                TextStyle.FULL, Locale.ENGLISH
        );
    }

    long calculateDifference(Date otherDate) {
        LocalDate d1 = LocalDate.of(year, month, day);
        LocalDate d2 = LocalDate.of(
                otherDate.year, otherDate.month, otherDate.day
        );

        return Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }

    void printDate() {
        LocalDate date = LocalDate.of(year, month, day);
        System.out.println(date.format(
                java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy")
                        .withLocale(Locale.ENGLISH)
        ));
    }

    public int compareTo(Date other) {
        if (year != other.year)
            return year - other.year;

        if (month != other.month)
            return month - other.month;

        return day - other.day;
    }
}

public class task11 {
    public static void main(String[] args) {

        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date d3 = new Date(31, 2, 2023);

        System.out.println("Check dates:");

        System.out.println(d1.isValidDate());
        System.out.println(d2.isValidDate());
        System.out.println(d3.isValidDate());

        System.out.println("Update date:");
        d1.updateDate(15, 5, 2023);
        d1.printDate();

        System.out.println("Day of week:");
        System.out.println(d1.getDayOfWeek());

        System.out.println("Difference:");
        System.out.println(d1.calculateDifference(d2));

        ArrayList<Date> dates = new ArrayList<>();

        dates.add(d1);
        dates.add(d2);
        dates.add(new Date(10, 3, 2022));

        Collections.sort(dates);

        System.out.println("Sorted dates:");

        for (Date d : dates) {
            d.printDate();
        }
    }
}

