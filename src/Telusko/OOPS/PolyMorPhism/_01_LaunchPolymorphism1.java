package Telusko.OOPS.PolyMorPhism;
class AeroPlane
{
    public void takingOff()
    {
        System.out.println("Aeroplane must takeoff in order to fly");
    }
    public void landing()
    {
        System.out.println("Aeroplane is landing");

    }


}
class CargoPlane extends AeroPlane
{
    public void takingOff()
    {
        System.out.println("Cargoplane require longer runway to takeoff");
    }
    public void fly()
    {
        System.out.println("CargoPlane is flying");
    }
//    public void landing()
//    {
//        System.out.println("Cargoplane is landing");
//
//    }
}
class FighterPlane extends AeroPlane
{
    public void takingOff()
    {
        System.out.println("Fighterplane require shorter runway to takeoff");
    }
    public void fly()
    {
        System.out.println("FighterPlane is flying");
    }
//    public void landing()
//    {
//        System.out.println("Fighterplane is landing");
//
//    }
}
public class _01_LaunchPolymorphism1 {
    public static void main(String[] args) {
       AeroPlane cp= new CargoPlane();
       cp.takingOff();
       cp.landing();
       ((CargoPlane)cp).fly(); //downcasting

       AeroPlane fp= new FighterPlane();
        fp.takingOff();
        fp.landing();
        //fp.fly();
        ((FighterPlane)fp).fly(); //downcasting
    }
}
