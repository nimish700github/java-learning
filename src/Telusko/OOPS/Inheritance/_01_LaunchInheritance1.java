package Telusko.OOPS.Inheritance;
class Telusko
{
    int age;
    void disp()
    {
        age = 10;
        System.out.println("Telusko is " + age +" year old");
    }
}
class Alien extends Telusko
{

}
public class _01_LaunchInheritance1 {
    public static void main(String[] args) {
//        Telusko t = new Telusko();
//        t.disp();
        Alien a = new Alien();
        a.disp();
    }
}
