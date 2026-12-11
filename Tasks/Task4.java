package Tasks;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Word: ");

        String word = sc.nextLine();

        String reversedSb = new StringBuilder(word).reverse().toString();

        if (word.equals(reversedSb)) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is not a Palindrome");
        }

    }
}