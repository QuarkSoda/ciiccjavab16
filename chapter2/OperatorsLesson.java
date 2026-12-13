package chapter2;

public class OperatorsLesson {
    public static void main(String[] args) {
        

        // shift ops
        System.out.println(2<<2); //8
        System.out.println(15>>1);//7
        //0 0 1 0
        //8 4 2 1

        //0 1 1 1  
        System.out.println(+3 + +6);
        int a = 0;
        System.out.println(a++);//0
        // System.out.println(a++ + a);//1
        System.out.println(a);//1
        System.out.println(++a);//2
        System.out.println(a);
        short x = 10;
        short y = 30;
        // short z = x*y;
         short z =(short) (x*y);
        System.out.println("z="+z);
        int c = 1;
        double b = 2;
        int f =(int) (c+b);

        byte b1 = -100;
        byte b2 =-29;
        // byte b3 =(byte) (b1+b2); //-128 to 127
        byte b3=0;
        b3+=b1+b2; // b3 =(type of b3) (b3+b1+b2);
        System.out.println("byte b3 = "+b3);
        boolean xx = false;
        boolean yy = (xx = true);
        if(xx = true)
            System.out.println("true");
        // true & true
        // true || true
        // false && true
        

       
    }
}