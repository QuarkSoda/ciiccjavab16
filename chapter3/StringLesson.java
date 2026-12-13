package chapter3;

public class StringLesson {
        String name = "fluffy";
        String a = "1";
        a = "0";
        a+="2"; //02
        a+="3"; //023
        String b = "1";
        String name2 = "fluffy";
        name = null;
        name2 = null;
        name="fluffy";
        String name3 = new String("fluffy");
        System.out.println(a);
        String word1 = "Stand alone";
        System.out.println("word replace = "+word1.replaceFirst("a", "e"));
        System.out.println(word1.toUpperCase());
        word1= word1.toUpperCase();
        System.out.println(word1.toLowerCase());
        System.out.println(word1);
        String trimSample = "       \t \n \t Marc Yim          \t \n";
        System.out.println(trimSample.trim());
        System.out.println(trimSample);
}
