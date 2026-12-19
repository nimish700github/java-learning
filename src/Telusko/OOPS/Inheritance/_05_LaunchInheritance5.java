package Telusko.OOPS.Inheritance;
class Telusko2{
    Telusko2()
    {
        System.out.println("Telusko 2 zero param Constructor");
    }
}
class Alien2 extends Telusko2{

}
public class _05_LaunchInheritance5 {
    public static void main(String[] args) {
        Alien2 a=new Alien2();
    }
}
