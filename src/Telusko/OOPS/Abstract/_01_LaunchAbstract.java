package Telusko.OOPS.Abstract;

abstract class  AeroPlaneAbstract
{
    public AeroPlaneAbstract()
    {
        System.out.println("AeroPlaneAbstract Constructor");
    }
    public abstract void takingOff();

    public abstract void landing();


}
class CargoPlaneAbstract extends AeroPlaneAbstract
{
    public void takingOff()
    {
        System.out.println("Cargoplane require longer runway to takeoff");
    }

    @Override
    public void landing() {
        System.out.println("CargoPlane is landing");
    }

    public void fly()
    {
        System.out.println("CargoPlane is flying");
    }
}
class FighterPlaneAbstract extends AeroPlaneAbstract
{
    public void takingOff() {
        System.out.println("Fighterplane require shorter runway to takeoff");
    }

    @Override
    public void landing() {
        System.out.println("FighterPlane is landing");
    }

    public void fly() {
        System.out.println("FighterPlane is flying");
    }
}
public class _01_LaunchAbstract {
    public static void main(String[] args) {
        AeroPlaneAbstract cp= new CargoPlaneAbstract();
        cp.takingOff();
        cp.landing();


        AeroPlaneAbstract fp= new FighterPlaneAbstract();
        fp.takingOff();
        fp.landing();


    }
}

