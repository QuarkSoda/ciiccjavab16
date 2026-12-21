package Tasks;
import java.util.*;
import static java.lang.Math.*;

public class Task9{

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static float divide(int a, int b) {
      if (b == 0) {
        throw new IllegalArgumentException("Cannot divide by zero");
      } 
      return (float) a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first num: ");
        int int1 = sc.nextInt();
        System.out.println("Enter your second num: ");
        int int2 = sc.nextInt();

        System.out.println("my methods: ");
        System.out.println(add(int1, int2));
        System.out.println(subtract(int1, int2));
        System.out.println(multiply(int1, int2));
        System.out.println(divide(int1, int2));

        System.out.println("lang.math methods: ");
        System.out.println(addExact(int1, int2));
        System.out.println(subtractExact(int1, int2));
        System.out.println(multiplyExact(int1, int2));
        System.out.println(floorDiv(int1, int2));

    }
}
