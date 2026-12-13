package chapter3;

public class EqualityOperatorLesson {
    public static void main(String[] args) {
        File x = new File("JavaFiles");
        File y = new File("JavaFiles");
        File z = x;
        System.out.println(x==y); //false
        System.out.println(x==z); // true

        
    }


}

class File{
    String name;
    File(String name){
        this.name = name;
    }
}