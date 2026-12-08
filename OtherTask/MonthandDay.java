package OtherTask;
import java.util.Scanner;

public class MonthandDay {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ThirtyOneDays = 31;
        int LeapYear = 28;
        int ThirtyDays = 30;

        System.out.println("select a month: ");
        int months = scanner.nextInt();

        switch (months) {
            case 1:
                System.out.println("January");
                System.out.println("Days + " + ThirtyOneDays);
                break;
            case 2:
                System.out.println("February");
                System.out.println("Days + " + LeapYear);
                break;
            case 3:
                System.out.println("March");
                System.out.println("Days + " + ThirtyOneDays);
                break;
        
            case 4:
                System.out.println("April");
                System.out.println("Days + " + ThirtyDays);
                break;
        
            case 5:
                System.out.println("May");
                System.out.println("Days + " + ThirtyOneDays);
                break;
        
            case 6:
                System.out.println("June");
                System.out.println("Days + " + ThirtyDays);
                break;
            case 7:
                System.out.println("July");
                System.out.println("Days + " + ThirtyOneDays);
                break;
            case 8:
                System.out.println("August");
                System.out.println("Days + " + ThirtyOneDays);
                break;
            case 9:
                System.out.println("September");
                System.out.println("Days + " + ThirtyDays);
                break;
            case 10:
                System.out.println("October");
                System.out.println("Days + " + ThirtyOneDays);
                break;
            case 11:
                System.out.println("November");
                System.out.println("Days + " + ThirtyDays);
                break;
            case 12:
                System.out.println("December");
                System.out.println("Days + " + ThirtyOneDays);
                break;
        
        
            default: System.out.println("Invalid Month ID");
                break;
        }
    }
}
