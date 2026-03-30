import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        int month = date.getMonthValue();
        int today = date.getDayOfMonth();

        date = date.minusDays(today - 1);
        DayOfWeek week = date.getDayOfWeek();
        int value = week.getValue();

        System.out.println("Mon Tue Wed Thu Fri Sat Sun");
        if(value == 1) System.out.print(" ");
        for(int i = 1 ;i < value ;++i ) {
            System.out.print("    ");
        }
        while(date.getMonthValue() == month){

            System.out.printf("%3d",date.getDayOfMonth());
            if(date.getDayOfMonth() == today)System.out.print("*");
            else System.out.print(" ");
            if(date.getDayOfWeek().getValue() == 7)System.out.println();

            date = date.plusDays(1);
            //if(date.getDayOfWeek().getValue() == 1)System.out.print(" ");
        }
        System.out.println();

    }
}