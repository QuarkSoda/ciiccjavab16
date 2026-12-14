package chapter4;

public class ReturnType {
    void startEngine(){
        System.out.println("Engine is running");
        //return;
    }
    int getAge(){
        return 23;
    }
    //Avocado getAvocado(){
    //    return new Avocado();
    //}

    boolean oddOrEven(int a){
        boolean result = (a%2==0) ? true : false;;
        return result;
    }
    public static void main(String[] args) {
        ReturnType rt = new ReturnType();
        System.out.println("Good Monring you are now " + rt.getAge()+ " years old");
        int y = 231;
        System.out.println("is this value " + y + " even number:" + rt.oddOrEven(y));
    }
}


//class Avocado() {

//}