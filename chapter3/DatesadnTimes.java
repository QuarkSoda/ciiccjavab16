package chapter3;

import java.time.*;

public class DatesadnTimes{
    public static void main(String[] args) {
        System.out.println(LocalTime.now());
        System.out.println(LocalDate.now());
        System.out.println(LocalDateTime.now());

        LocalDate date1 = LocalDate.of(2003, 11, 28);
        LocalDate date2 = LocalDate.of(2015, Month.JANUARY, 28);

        LocalTime time1 = LocalTime.of(6, 15); //hours minutes 
        LocalTime time2 = LocalTime.of(6, 15, 30); //hours minutes seconds
        LocalTime time3 = LocalTime.of(6, 15, 30, 2000); //hours minutes seconds nanoseconds
        //upper limit of time is 12 for hours 60 for minutes 60 for seconds

        LocalDateTime ldt1 = LocalDateTime.of(2003, Month.NOVEMBER, 28, 6, 15); //year month date hours minutes seconds etc
        LocalDateTime ldt2 = LocalDateTime.of(date2, time3);

        //LocalDate plus or minus - Years, Months, Weeks, Days if you have objects ex: plusYears etc
        System.out.println(date1.plusDays(21).minusWeeks(2)); // can go past 30 days
        //date1 = date1.plusDays(40) needs to be assigned like this to work past terminal

        //LocalTime plus or minus - Hours, Minutes, Seconds, Nanos

        System.out.println(time1.plusHours(1).minusMinutes(10)); //just like date it needs to be assigned

        //LocalDateTime plus or minus -Years, Months, Weeks, Days, Hours, Minutes, Seconds, Nanos
        System.out.println(ldt1.plusDays(21).plusHours(2));


        LocalDate dob = LocalDate.of(2003, 11, 28);
        Period age = Period.between(dob, LocalDate.now());

        System.out.println("You are now " + age.getYears() + " years old");

        LocalTime timeIn = LocalTime.of(6,25);
        Duration workHours = Duration.between(timeIn, LocalTime.of(16, 0));
        
        System.out.println(workHours);
    }    
}