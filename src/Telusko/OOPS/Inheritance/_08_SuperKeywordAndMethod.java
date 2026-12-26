package Telusko.OOPS.Inheritance;
class Parent
{
    int i =10;
    void disp()
    {
        System.out.println("Disp of Parent");
    }
}
class Child extends Parent
{
    int i = 100;
    void alpha()
    {
        System.out.println("alpha");
        System.out.println(i);
        System.out.println(super.i);
        super.disp();
        disp();
    }
    void disp()
    {
        System.out.println("Disp of Child");
    }
}
public class _08_SuperKeywordAndMethod {
    public static void main(String[] args) {
        new Child().alpha();
    }
}
