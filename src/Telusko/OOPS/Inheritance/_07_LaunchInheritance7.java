package Telusko.OOPS.Inheritance;
class Alpha
{
    int a, b;
    public Alpha()
    {
        a=10;
        b=20;
        System.out.println("Alpha Zero Param Constructor");
    }
    public Alpha(int a, int b)
    {
        this.a=a;
        this.b=b;
        System.out.println("Param Constructor of Alpha");
    }
}
class Beta extends Alpha
{
    int x, y;
    public Beta()
    {
        x=10;
        y=20;
        System.out.println("Beta Zero Param Constructor");
    }
    public Beta(int x, int y)
    {
       super(60,70); //if want to call parametrised constructor of Alpha
        this.x=x;
        this.y=y;
        System.out.println("Param Constructor of Beta");
    }
    public void disp()
    {
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println("x: " + x);
        System.out.println("y: " + y);
    }
}
public class _07_LaunchInheritance7 {
    public static void main(String[] args) {
//        Alpha a=new Alpha(60,70); this doesnt work
        Beta b=new Beta(40,50);
        b.disp();
        Beta b1=new Beta();
        b1.disp();

    }
}
