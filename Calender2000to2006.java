import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;

public class Calendar2000to2006 {

    public static void main(String[] args) {
        for (int year = 2000; year <= 2006; year++) {
            System.out.println("Calendar for year: " + year);
            for (Month month : Month.values()) {
                printMonthCalendar(year, month);
                System.out.println();
            }
            System.out.println("---------------------------------------------\n");
        }
    }

    private static void printMonthCalendar(int year, Month month) {
        System.out.println("      " + month + " " + year);
        System.out.println("Su Mo Tu We Th Fr Sa");

        LocalDate firstDay = LocalDate.of(year, month, 1);
        int valueOfFirstDay = firstDay.getDayOfWeek().getValue(); 
        // DayOfWeek.getValue(): Monday=1,... Sunday=7

        // Adjust so Sunday=0,... Saturday=6 for calendar printing
        int start = (valueOfFirstDay % 7);

        // Print leading spaces for the first week
        for (int i = 0; i < start; i++) {
            System.out.print("   ");
        }

        int lengthOfMonth = month.length(firstDay.isLeapYear());

        for (int day = 1; day <= lengthOfMonth; day++) {
            System.out.printf("%2d ", day);

            if ((day + start) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}
