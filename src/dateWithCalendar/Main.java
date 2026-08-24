package dateWithCalendar;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class Main {
    public  static void main(String[] args) throws ParseException {

        // Here I put a pdf about the Java Date type, it's in Portuguese because of the course I'm learning from.

        SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        sdf3.setTimeZone(TimeZone.getTimeZone("GMT"));
        // Above: Instancing some Date formats

        Date x1 = new Date(); // -> current Date-time
        Date x2 = new Date(System.currentTimeMillis()); // -> current Date-time with milliseconds
        Date x3 = new Date(0L); // -> first date-time from 1970
        Date x4 = new Date(1000L * 60L * 60L * 5L); // -> calculation of 5 hours ahed first date-time

        Date y1 = sdf1.parse("25/06/2018");
        Date y2 = sdf2.parse("25/06/2018 15:42:07");
        Date y3 = Date.from(Instant.parse("2018-06-25T15:42:07Z"));
        // Above: instancing some fictional date-times

        // Below: Printing all
        System.out.println("y1: " + sdf2.format(y1));
        System.out.println("y2: " + sdf2.format(y2));
        System.out.println("y3: " + sdf2.format(y3));
        System.out.println("x1: " + sdf2.format(x1));
        System.out.println("x2: " + sdf2.format(x2));
        System.out.println("x3: " + sdf2.format(x3));
        System.out.println("x4: " + sdf2.format(x4));
        System.out.println("-----------------------");
        System.out.println("y1: " + sdf3.format(y1)); // -> GMT fuse (sdf3)
        System.out.println("y2: " + sdf3.format(y2));
        System.out.println("y3: " + sdf3.format(y3));
        System.out.println("x1: " + sdf3.format(x1));
        System.out.println("x2: " + sdf3.format(x2));
        System.out.println("x3: " + sdf3.format(x3));
        System.out.println("x4: " + sdf3.format(x4));

        System.out.println();
        System.out.println("-----------------------");
        System.out.println();
        System.out.println("Manipulating Date with Calendar:");

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        Date d = Date.from(Instant.parse("2018-06-25T15:42:07Z"));

        System.out.println(sdf.format(d)); // -> just checking the date

        Calendar cal = Calendar.getInstance();
        cal.setTime(d);
        cal.add(Calendar.HOUR_OF_DAY, 4);
        d = cal.getTime();
        // Above: Adding more 4 hours to d Date

        int minutes = cal.get(Calendar.MINUTE); // -> Showing just the minutes
        int month = 1 + cal.get((Calendar.MONTH)); // -> Showing just the month, it's plus 1 because for the Calendar, MONTH start with 0.

        // Below: Printing all
        System.out.println(sdf.format(d));
        System.out.println("Minutes: " + minutes);
        System.out.println("Month: " + month);

    }
}
