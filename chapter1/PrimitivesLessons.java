package chapter1;

public class PrimitivesLessons {
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        short s = 129; //short can handle a little bit more but cant with much larger values unlike int which can fit any positive value up until MAX_VALUE
        byte b = 1; //byte can only handle min values
        float f = 3.00f; //float can work as an integer but unlike JS it needs an f in every number
        double d = 5.6; //double can accept floats 
        char c = 'a'; //can fit any single letter or number in the ASCII table
        boolean t = true; //you already know this similar to JS boolean
        long i = 23L; //it accepts impossible values that goes beyond the average MAX and MIN values
    }
}
//remember to take the link in github to send the task1
