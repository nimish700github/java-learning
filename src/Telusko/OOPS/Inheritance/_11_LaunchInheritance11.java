package Telusko.OOPS.Inheritance;
class Demo4
{
    static int a;
    public static void disp()
    {
        a=10;
        System.out.println(a + " Parent class disp");
    }
}
class Demo5 extends Demo4
{
    public static void disp() // Method Hiding
    {
        a=10;
        System.out.println(a + " child class disp");
    }
}
public class _11_LaunchInheritance11 {
    public static void main(String[] args) {
        Demo4 d=new Demo5();
        d.disp();

        //Demo4.disp();
        System.out.println("**********");
        //Demo5.disp();
        Demo5 d2=new Demo5();
        d2.disp();
    }
}
