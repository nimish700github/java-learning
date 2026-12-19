package Telusko.OOPS.Static;
//WAP to count number of objects created
class Alien
{
    int age;
    static int count;

    {
        System.out.println("Non Static Block or Java Initialisation Block");
        count++;
    }
    Alien()
    {
        age = 16;
    }
    Alien(int age)
    {
        this.age=age;
    }
}

public class _03_NoOfObjectsCreated {
    public static void main(String[] args) {
        Alien alien1 = new Alien();
        System.out.println(Alien.count);
        Alien alien2 = new Alien(16);
        System.out.println(Alien.count);
        Alien alien3 = new Alien();
        System.out.println(Alien.count);
    }
}
