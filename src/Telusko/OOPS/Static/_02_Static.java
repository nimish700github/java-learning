package Telusko.OOPS.Static;

class Alpha
{
    static  int num1;
    int num2;
    static
    {
        num1=4;
        System.out.println("Static Block");
    }
    {
        System.out.println("Java Block --> Non static");
    }
    Alpha()
    {
        num2=5;
        System.out.println("Alpha Constructor");
    }
    static void disp()
    {
        System.out.println("static display method");
        System.out.println(num1);

    }
    void disp1()
    {
        System.out.println("Non static display method");
        System.out.println(num1);
        System.out.println(num2);
    }
}
public class _02_Static {

    public static void main(String[] args) {
        System.out.println("Main method");
        Alpha.disp();
        Alpha alpha = new Alpha();
        alpha.disp1();
        Alpha alpha2 = new Alpha();
        alpha2.disp1();
    }
}
