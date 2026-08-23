package dateTimeContinuation;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // -> copping some variables we created on "dateTimeDemo" package which we are going to need
        LocalDate d04 = LocalDate.parse("2022-07-20");
        LocalDateTime d05 = LocalDateTime.parse("2022-07-20T01:30:26");
        Instant d06 = Instant.parse("2022-07-20T01:30:26Z");

        for (String s : ZoneId.getAvailableZoneIds()) { // -> printing all zone Ids we can use just for showing
            System.out.println(s);
        };

        System.out.println();
        System.out.println("Now start our learning:");
        LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
        LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("Portugal"));
        LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault()); // -> converting for our system default fuse
        LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("Portugal")); // -> now it's converting for Portugal fuse available on the for we did before

        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r3 = " + r3);
        System.out.println("r4 = " + r4);
        System.out.println();

        System.out.println("d04 dia = " + d04.getDayOfMonth()); // -> literally getting the day of month from d04
        System.out.println("d04 dia = " + d04.getMonthValue()); // -> now for month value
        System.out.println("d04 dia = " + d04.getYear()); // -> now for year value

        System.out.println("d05 hora = " + d05.getHour()); // -> the command is very intuitive so it's literally just read to understand
        System.out.println("d05 minuto = " + d05.getMinute());
    }
}
