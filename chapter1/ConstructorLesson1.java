package chapter1;

public class ConstructorLesson1 {
    //public static void main(String[] args) {
    //    Chicken c1 = new Chicken();
    //  Chicken c2 = new Chicken();
    //    System.out.println();
    //}

}

class Chicken {
    int numEggs = 0;
    String name;
    public Chicken() {
        name = "Duke";
    }
}

class Swan {
    int numberEggs;
    public static void main(String[] args) {
        Swan mother = new Swan();
        mother.numberEggs = 1;
        System.out.println("number of eggs " + mother.numberEggs);
    }
}

class Name {
    String first = "Gert ";
    String last = "Fonda";
    String full = first+last;

    public static void main(String[] args) {
        Name name1 = new Name();
        System.out.println(name1.full);
        name1.first = "Lili";
        name1.last = "Milic";
        System.out.println(name1.first);
    }
}