package chapter4;

public class AccessModifier {
    public void greetMe(){
        System.out.println("Hello World! public");
    }

    private void greetMe2(){
        System.out.println("Hello World! private");
    }

    protected void greetMe3(){
        System.out.println("Hello World! protected");
    }

    void greetMe4() {
        System.out.println("Hello World! default");
    }
    //private modifier can only be accessed by the same file
    //how to call a method
    public static void main(String[] args) {
        AccessModifier acm1 = new AccessModifier();
        acm1.greetMe();
        //acm1.greetMe2();
        acm1.greetMe3();
        acm1.greetMe4();
    }
}


//can be done in another folder as long as the method is public or protected

class Moonflower extends AccessModifier{
    public static void main(String[] args) {
        Moonflower mf = new Moonflower();
        mf.greetMe();
        mf.greetMe3();
    }
}