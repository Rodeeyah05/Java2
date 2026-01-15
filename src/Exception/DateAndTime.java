package Exception;

import java.time.*;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;

public class DateAndTime {
    public static void main(String[] args) {
        LocalDateTime dateObj = LocalDateTime.now();
        System.out.println("Date: " + dateObj);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String date = dateObj.format(formatter);
        System.out.println("Date: " + date);

        LocalDate birthday = LocalDate.of(1990, 1, 1);
        System.out.println("Birthday: " + birthday);

        LocalDate nextWeek = LocalDate.now().plusWeeks(1);
        System.out.println("Next Week: " + nextWeek);

        LocalDate lastMonth = LocalDate.now().minusMonths(1);
        System.out.println("Last Month: " + lastMonth);

        LocalDate date1 = LocalDate.now();
        int year = date1.getYear();
        int month = date1.getMonthValue();
        int day = date1.getDayOfMonth();

        DayOfWeek dayOfWeek = date1.getDayOfWeek();
        System.out.println("Day of Week: " + dayOfWeek);
        System.out.println("Full Date:"+ year + "-" + month + "-" + day);

        LocalDate registered = LocalDate.of(2025,12,12);
        boolean expired = registered.plusYears(0).isBefore(LocalDate.now());
        System.out.println(expired);

        LocalDate dob = LocalDate.of(2009,12,12);

        int age = Period.between(dob,LocalDate.now()).getYears();
        System.out.println(age);

    }



}
