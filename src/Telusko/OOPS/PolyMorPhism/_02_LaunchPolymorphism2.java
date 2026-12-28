package Telusko.OOPS.PolyMorPhism;
class AeroPlane1
{
    public void takingOff()
    {
        System.out.println("Aeroplane must takeoff in order to fly");
    }
    public void landing()
    {
        System.out.println("Aeroplane is landing");

    }


    public void fly() {
        System.out.println("AeroPlane if flying");
    }
}
class CargoPlane1 extends AeroPlane1
{
    public void takingOff()
    {
        System.out.println("Cargoplane require longer runway to takeoff");
    }
    public void fly()
    {
        System.out.println("CargoPlane is flying");
    }
    public void landing()
    {
        System.out.println("Cargoplane is landing");

    }
}
class FighterPlane1 extends AeroPlane1
{
    public void takingOff()
    {
        System.out.println("Fighterplane require shorter runway to takeoff");
    }
    public void fly()
    {
        System.out.println("FighterPlane is flying");
    }
    public void landing()
    {
        System.out.println("Fighterplane is landing");

    }
}
class PassengerPlane1 extends AeroPlane1
{
    public void takingOff()
    {
        System.out.println("PassengerPlane1 require medium runway to takeoff");
    }
    public void fly()
    {
        System.out.println("PassengerPlane1 is flying");
    }
    public void landing()
    {
        System.out.println("PassengerPlane1 is landing");

    }
}
public class _02_LaunchPolymorphism2 {
    public static void main(String[] args) {
        CargoPlane1 cp=new CargoPlane1();
        FighterPlane1 fp=new FighterPlane1();
        PassengerPlane1 pp=new PassengerPlane1();

        AeroPlane1 aeroplane;

        aeroplane = cp;

        aeroplane.takingOff();
        aeroplane.landing();
        aeroplane.fly();

        System.out.println("****************");

        aeroplane = fp;
        aeroplane.takingOff();
        aeroplane.landing();
        aeroplane.fly();

        System.out.println("****************");

        aeroplane = pp;
        aeroplane.takingOff();
        aeroplane.landing();
        aeroplane.fly();


    }
}
