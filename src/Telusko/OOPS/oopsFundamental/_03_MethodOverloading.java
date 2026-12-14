package Telusko.OOPS.oopsFundamental;
class AdditionClac{
    int add(int n1, int n2)
    {
        return n1+n2;
    }
    int add(int n1, int n2, int n3)
    {
        return n1+n2+n3;
    }
    double add(int n1, double n2)
    {
        return n1+n2;
    }
    double add(double n2, int n1) //order of parameter can also work
    {
        return n1+n2;
    }

    double add(double n1, double n2)
    {
        return n1+n2;
    }
    double add(int n1, double n2, double n3)
    {
        return n1+n2+n3;
    }
    double add(double n1, double n2, double n3)
    {
        return n1+n2+n3;
    }
}
public class _03_MethodOverloading {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        int z = 30;
        double a = 10.5;
        double b = 20.5;
        double c = 30.5;

        AdditionClac cal = new AdditionClac();
        System.out.println(cal.add(x,y));
        System.out.println(cal.add(a,b));
        System.out.println(cal.add(x,y,z));
        System.out.println(cal.add(a,b,c));

    }
}
