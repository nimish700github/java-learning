package Telusko.OOPS.Inheritance;
class AeroPlane1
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
class CargoPLane1 extends AeroPlane1
{
    void fly(){
        System.out.println("CargoPlane takes time to takeoff");

    }
    void takeOff(){
        System.out.println("CargoPlane takesoff");
    }
}

public class _06_LaunchInheriotance6 {
    public static void main(String[] args) {
        AeroPlane1 plane=new CargoPLane1();//Upcasting
        plane.fly();
        plane.landing();
        ((CargoPLane1) plane).takeOff();//DownCasting

    }
}
