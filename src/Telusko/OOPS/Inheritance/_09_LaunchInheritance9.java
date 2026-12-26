package Telusko.OOPS.Inheritance;
class Plane
{

}
class FighterPlane extends Plane{

}
class Animal
{
    public void eat(String FoodType)
    {
        System.out.println("animals are required to eat");
    }
    void sleep()
    {
        System.out.println("Animal is sleeping");
    }
//    private void sleep() //Private method can never be inherited
//    {
//        System.out.println("Animal is sleeping");
//    }
//    public void running()
//    {
//        System.out.println("Animal is runnig");
//    }
    public Plane running()
    {
        System.out.println("Animal is running");
        Plane p=new Plane();
        return p;
    }
}
class Tiger extends Animal
{
//        void eat() //1// we cannot reduce the visibility while overriding inherited method
//        {
//            System.out.println("Tiger Hunts and eat");
//        }

    @Override
    public void eat(String FoodType) {
        System.out.println("Tiger hunts and eat");
    }
    public void eat() //5// its an  overloaded method of Child class and hence it is a specialised method of child class
    {
        System.out.println("Tiger hunts and eat");
    }
    protected void sleep()
    {
        System.out.println("Tiger is sleeping");//2// we can increase the visibility while overriding inherited method
    }
//    public int running() //3// primitive return type cannot be changed
//    {
//        System.out.println("Tiger is runnig to hunt");
//        return 10;
//    }

    public FighterPlane running() //4// Co-Varient return type, these are such a return type where there is is-A relationship.
    {
        System.out.println("Tiger is running to hunt");
        FighterPlane fp=new FighterPlane();
        return fp;
    }
}
public class _09_LaunchInheritance9 {
    public static void main(String[] args) {
        Tiger t=new Tiger();
        t.eat();
    }
}
