package dateTimeCalculations;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {

        // -> copping some variables we created on "dateTimeDemo" package which we are going to need
        LocalDate d04 = LocalDate.parse("2022-07-20");
        LocalDateTime d05 = LocalDateTime.parse("2022-07-20T01:30:26");
        Instant d06 = Instant.parse("2022-07-20T01:30:26Z");

        LocalDate pastWeekLocalDate = d04.minusDays(7); // -> we are instancing a new date subtracting 7 days from d04
        // -> minusDays(7) = minusWeeks(1) || plusDays(7) = plusWeeks(1)
        LocalDate nextWeekLocalDate = d04.plusWeeks(1); // -> 1 week is the same at 7 days obviously
        // -> you can use plus/minusYears(), plus/minusDays(), etc.

        System.out.println("pastWeekLocalDate = " + pastWeekLocalDate);
        System.out.println("nextWeekLocalDate = " + nextWeekLocalDate);

        LocalDateTime pastWeekLocalDateTime = d05.minusDays(7); // -> or minusWeeks(1)
        LocalDateTime nextWeekLocalDateTime = d05.plusDays(7); // -> or plusWeeks(1)
        // -> the difference here it's because you can add or subtract seconds, minutes, hours, etc.
        // -> because d05 it's a different time format, a specific one

        System.out.println("pastWeekLocalDateTime = " + pastWeekLocalDateTime);
        System.out.println("nextWeekLocalDateTime = " + nextWeekLocalDateTime);

        Instant pastWeekInstant = d06.minus(7, ChronoUnit.DAYS);
        Instant nextWeekInstant = d06.plus(7, ChronoUnit.DAYS);
        // -> this minus/plus format it's because d06 we use Instant, so if we want to add or subtract days/months/years/etc.
        // -> we have to use plus(number, ChronoUnit.Days/Months/Years/etc.)

        System.out.println("pastWeekInstant = " + pastWeekInstant);
        System.out.println("nextWeekInstant = " + nextWeekInstant);

        Duration t1 = Duration.between(pastWeekLocalDateTime, d05); // -> very intuitive command too
        // -> but here we create a variable to save the method Duration.between
        Duration t2 = Duration.between(pastWeekLocalDate.atStartOfDay(), d04.atStartOfDay());
        Duration t3 = Duration.between(pastWeekInstant, d06);
        Duration t4 = Duration.between(d06, pastWeekInstant); // -> if we invert the dates, the result will be inverted too

        System.out.println("t1 dias = " + t1.toDays()); // -> and here we instance if we want the duration between those dates in days/months/yeas/etc.
        System.out.println("t2 dias = " + t2.toDays());
        System.out.println("t3 dias = " + t3.toDays());
        System.out.println("t4 dias = " + t4.toDays());
    }
}
