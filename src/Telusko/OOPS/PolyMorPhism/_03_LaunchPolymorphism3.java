package Telusko.OOPS.PolyMorPhism;

class AeroPlane2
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
class CargoPlane2 extends AeroPlane2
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
class FighterPlane2 extends AeroPlane2
{
    public void takingOff()
    {
        System.out.println("FighterPlane require shorter runway to takeoff");
    }
    public void fly()
    {
        System.out.println("FighterPlane is flying");
    }
    public void landing()
    {
        System.out.println("FighterPlane is landing");

    }
}
class PassengerPlane2 extends AeroPlane2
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
class Airport
{
    public void Permit(AeroPlane2 aeroplane) // AeroPlane2 aeroplane=new CargoPlane2
    {
        aeroplane.takingOff();
        aeroplane.fly();
        aeroplane.landing();
    }
}

public class _03_LaunchPolymorphism3 {
    public static void main(String[] args) {
        CargoPlane2 cp=new CargoPlane2();
        FighterPlane2 fp=new FighterPlane2();
        PassengerPlane2 pp=new PassengerPlane2();

        Airport a=new Airport();
        a.Permit(cp);
        a.Permit(fp);
        a.Permit(pp);
    }
}
