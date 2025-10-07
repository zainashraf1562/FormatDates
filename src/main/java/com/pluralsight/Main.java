package com.pluralsight;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Formatter;
import java.util.TimeZone;

public class Main {
    public static void main(String[] args) {
        LocalDate dateToday = LocalDate.now();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String newDate = dateToday.format(dateFormatter);
        System.out.println(newDate);

        System.out.println(dateToday);

        DateTimeFormatter dateFormatterTwo = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String formattedDate = dateToday.format(dateFormatterTwo);
        System.out.println(formattedDate);

        LocalDateTime rightNow = LocalDateTime.now();


        ZonedDateTime timeZone = ZonedDateTime.now(ZoneId.of("GMT"));
        DateTimeFormatter zonedFormatter = DateTimeFormatter.ofPattern("EEEE, MMM d, yyyy  hh:mm");
        String zonedTime = timeZone.format(zonedFormatter);
        System.out.println(zonedTime);

        System.out.println();

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("h:mm 'on' dd-MMM-yyyy");
        String newDateTime = rightNow.format(dateTimeFormatter);
        System.out.println(newDateTime);





    }
}
