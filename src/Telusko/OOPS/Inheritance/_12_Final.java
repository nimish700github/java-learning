package Telusko.OOPS.Inheritance;
//final class Plane1
//{
//    public void fly()
//    {
//        System.out.println("Plane is flying");
//    }
//}
class Plane1
{
    final static int age=10; //can have final static variable
   final public void fly()
    {
//        age=20; Final variables are constant.
        System.out.println("Plane is flying");
    }

//    final public static void fly() // can have static with final
//    {
//
//        System.out.println("Plane is flying");
//    }
//    final Plane1 // we can not have final constructor
//    {
//
//    }
}
class FighterPlane1 extends Plane1
{
//    final public void fly() //Cannot override the final methods
//    {
//        System.out.println("Plane is flying");
//    }
}
public class _12_Final {
    public static void main(String[] args) {
        FighterPlane1 fp=new FighterPlane1();
        fp.fly();
    }
}
