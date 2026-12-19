package Telusko.OOPS.Inheritance;
class AeroPlane
{
    void fly()
    {
        System.out.println("AeroPlane flies");
    }
    void landing()
    {
        System.out.println("AeroPLaneis landing");
    }
}
class CargoPLane extends AeroPlane
{

}
class PassengerPlane extends AeroPlane
{

}
public class _02_LaunchInheritance2 {
    public static void main(String[] args) {
        CargoPLane cp = new CargoPLane();
        cp.fly();
        cp.landing();
        PassengerPlane pp=new PassengerPlane();
        pp.fly();
        pp.landing();
    }
}
