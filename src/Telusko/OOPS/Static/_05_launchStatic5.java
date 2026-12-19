package Telusko.OOPS.Static;
class Beta
{
    static int beta =4;
    static void disp()
    {
        System.out.println("Disp static method");
    }
    void show()
    {
        System.out.println("Show non static method");
    }
}
public class _05_launchStatic5 {
    public static void main(String[] args) {
        Beta.disp();
        Beta b = new Beta();
        b.disp();
        b.show();
        System.out.println(Beta.beta);
    }
}
