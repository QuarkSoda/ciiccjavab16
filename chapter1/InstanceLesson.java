package chapter1;

public class InstanceLesson {
    InstanceLesson() {
        code = 0;
    }
    int code = 1;
    {
        System.out.println(code);
    }
    public static void main(String[] args) {
        InstanceLesson ini = new InstanceLesson();
        System.out.println(ini.code);
        {System.out.println("Feathers");} //curly brace has no purpose
    }
    {
        System.out.println("Snowy");
        code = 1223123;
        System.out.println(code);    
    }
 
}
